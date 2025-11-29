package dev.markguiang.gossipglomers.message;

public class EchoBody {
  public record Request(String type, String echo, Integer msg_id) implements Body.Request {}

  public record Response(String type, String echo, Integer msg_id, Integer in_reply_to)
      implements Body.Response {}

  public static EchoBody.Response createResponse(String echo, Integer in_reply_to) {
    return new Response("echo_ok", echo, null, in_reply_to);
  }
}
