package dev.markguiang.gossipglomers.handler;

import dev.markguiang.gossipglomers.Outside;
import dev.markguiang.gossipglomers.message.InitBody;
import dev.markguiang.gossipglomers.message.Message;

import static io.vavr.API.$;
import static io.vavr.API.Case;
import static io.vavr.API.Match;
import static io.vavr.Predicates.instanceOf;

public final class Init implements Handler {
  @Override
  public void handle(Message message, Outside outside) {
    outside.fireAndForget(
        Match(message.body())
            .of(
                Case(
                    $(instanceOf(InitBody.Request.class)),
                    (ir) ->
                        new Message(
                            message.dest(), message.src(), InitBody.createResponse(ir.msg_id())))));
  }
}
