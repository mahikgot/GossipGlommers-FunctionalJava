package dev.markguiang.gossipglomers.message;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import java.util.Optional;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({
  @JsonSubTypes.Type(value = Body.EchoRequest.class, name = "echo"),
})
public sealed interface Body {
  public sealed interface Request extends Body {}

  public record EchoRequest(String type, String echo, Integer msg_id) implements Request {}

  public sealed interface Response extends Body {}

  public record EchoResponse(String type, String echo, Integer msg_id, Integer in_reply_to)
      implements Response {}

  public static EchoResponse echoResponse(String echo, Integer in_reply_to) {
    return new EchoResponse("echo_ok", echo, null, in_reply_to);
  }

  public static EchoResponse echoResponse(String echo, Integer in_reply_to, Integer msg_id) {
    return new EchoResponse("echo_ok", echo, msg_id, in_reply_to);
  }
}
