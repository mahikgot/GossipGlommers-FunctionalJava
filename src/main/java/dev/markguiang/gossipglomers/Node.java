package dev.markguiang.gossipglomers;

import dev.markguiang.gossipglomers.message.Body;
import dev.markguiang.gossipglomers.message.Message;
import io.vavr.collection.Stream;
import io.vavr.control.Either;
import io.vavr.control.Try;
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

  private void handle(Either<String, Message> either) {
    Thread.ofVirtual()
        .start(
            () -> {
              either
                  .peekLeft(System.out::println)
                  .peek(
                      message -> {
                        switch (message.body()) {
                          case Body.EchoRequest e -> new Echo().handle(message, os);
                          default -> System.out.println("Not a request");
                        }
                      });
            });
  }

  public void listen() {
    os.receiveMessages().forEach(this::handle);
  }

  @FunctionalInterface
  public interface Handler {
    void handle(Message message, Outside outside);
  }
}
