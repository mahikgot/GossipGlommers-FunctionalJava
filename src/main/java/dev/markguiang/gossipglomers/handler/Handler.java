package dev.markguiang.gossipglomers.handler;

import dev.markguiang.gossipglomers.Outside;
import dev.markguiang.gossipglomers.message.Message;

// TODO add default cases to implems
@FunctionalInterface
public interface Handler {
    void handle(Message message, Outside outside);
}
