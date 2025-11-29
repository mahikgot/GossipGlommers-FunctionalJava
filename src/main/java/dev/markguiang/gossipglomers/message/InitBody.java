package dev.markguiang.gossipglomers.message;

import java.util.List;

public class InitBody {
  public record Request(String type, Integer msg_id, String node_id, List<String> node_ids)
      implements Body.Request {}

  public record Response(String type, Integer in_reply_to) implements Body.Response {}

  public static Response createResponse(Integer in_reply_to) {
    return new Response("init_ok", in_reply_to);
  }
}
