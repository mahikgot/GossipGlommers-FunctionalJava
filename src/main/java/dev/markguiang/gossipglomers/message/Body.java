package dev.markguiang.gossipglomers.message;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import java.util.List;

@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,
    include = JsonTypeInfo.As.EXISTING_PROPERTY,
    property = "type")
@JsonSubTypes({
  @JsonSubTypes.Type(value = Body.EchoRequest.class, name = "echo"),
  @JsonSubTypes.Type(value = Body.InitRequest.class, name = "init"),
})
public sealed interface Body {
  public sealed interface Request extends Body {}

  public record EchoRequest(String type, String echo, Integer msg_id) implements Request {}

  public record InitRequest(String type, Integer msg_id, String node_id, List<String> node_ids)
      implements Request {}

  public sealed interface Response extends Body {}

  public record EchoResponse(String type, String echo, Integer msg_id, Integer in_reply_to)
      implements Response {}

  public record InitResponse(String type, Integer in_reply_to) implements Response {}

  public static EchoResponse echoResponse(String echo, Integer in_reply_to) {
    return new EchoResponse("echo_ok", echo, null, in_reply_to);
  }

  public static EchoResponse echoResponse(String echo, Integer in_reply_to, Integer msg_id) {
    return new EchoResponse("echo_ok", echo, msg_id, in_reply_to);
  }

  public static InitResponse initResponse(Integer in_reply_to) {
    return new InitResponse("init_ok", in_reply_to);
  }
}
