package dev.markguiang.gossipglomers;

import dev.markguiang.gossipglomers.handler.Echo;
import dev.markguiang.gossipglomers.handler.Init;
import dev.markguiang.gossipglomers.message.Body;
import dev.markguiang.gossipglomers.message.EchoBody;
import dev.markguiang.gossipglomers.message.InitBody;
import dev.markguiang.gossipglomers.message.Message;
import io.vavr.control.Either;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.util.Scanner;

@Component
public final class Node {

  private final Scanner sc;
  private final ObjectMapper oj;
  private final Outside os;

  public Node(Scanner sc, ObjectMapper oj, Outside os) {
    this.sc = sc;
    this.oj = oj;
    this.os = os;
  }

  // TODO create errorHandler for peekLeft and default case
  // TODO dont instantiate handlers on request, make dispatcher
  private void handle(Either<String, Message> either) {
    Thread.ofVirtual()
        .start(
            () -> {
              either
                  .peekLeft((_) -> System.out.println("not a request"))
                  .peek(
                      message -> {
                        switch (message.body()) {
                          case EchoBody.Request _ -> new Echo().handle(message, os);
                          case InitBody.Request _ -> new Init().handle(message, os);
                          case Body.Response response -> {
                            System.out.println("not a request");
                          }
                        }
                      });
            });
  }

  public void listen() {
    os.receiveMessages().forEach(this::handle);
  }
}
