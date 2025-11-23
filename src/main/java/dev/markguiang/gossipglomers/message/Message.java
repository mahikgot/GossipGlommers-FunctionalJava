package dev.markguiang.gossipglomers.message;

public final record Message(String src, String dest, Body body) {}
