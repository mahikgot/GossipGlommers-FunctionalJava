package dev.markguiang.gossipglomers.handler;

import dev.markguiang.gossipglomers.Outside;
import dev.markguiang.gossipglomers.message.Message;

@FunctionalInterface
public interface Handler {
    void handle(Message message, Outside outside);
}
