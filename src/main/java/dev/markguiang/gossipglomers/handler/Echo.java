package dev.markguiang.gossipglomers.handler;

import dev.markguiang.gossipglomers.Outside;
import dev.markguiang.gossipglomers.message.Body;
import dev.markguiang.gossipglomers.message.Message;

import static io.vavr.API.$;
import static io.vavr.API.Case;
import static io.vavr.API.Match;
import static io.vavr.Predicates.instanceOf;

public final class Echo implements Handler {
  @Override
  public void handle(Message message, Outside outside) {
    outside.fireAndForget(
        Match(message.body())
            .of(
                Case(
                    $(instanceOf(Body.EchoRequest.class)),
                    er ->
                        new Message(
                            message.dest(),
                            message.src(),
                            Body.echoResponse(er.echo(), er.msg_id())))) // no msg_id input
        );
  }
}
