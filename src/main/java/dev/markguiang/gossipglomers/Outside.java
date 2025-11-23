package dev.markguiang.gossipglomers;

import dev.markguiang.gossipglomers.message.Message;
import io.vavr.collection.Stream;
import io.vavr.control.Either;
import io.vavr.control.Try;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.util.Scanner;
import java.util.function.Function;

@Component
public class Outside {
  private final ObjectMapper oj;
  private final Scanner s;

  public Outside(ObjectMapper oj, Scanner s) {
    this.oj = oj;
    this.s = s;
  }

  void fireAndForget(Message message) {
    oj.writeValue(System.out, message);
  }

  Stream<Either<String, Message>> receiveMessages() {
    return Stream.continually(
        () ->
            Try.of(s::nextLine)
                .toEither()
                .mapLeft(Throwable::getMessage)
                .flatMap(msg -> Try.of(() -> oj.readValue(msg, Message.class)).toEither(msg)));
  }
}
