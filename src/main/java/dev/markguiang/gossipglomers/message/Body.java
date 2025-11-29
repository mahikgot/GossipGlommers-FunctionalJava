package dev.markguiang.gossipglomers.message;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,
    include = JsonTypeInfo.As.EXISTING_PROPERTY,
    property = "type")
@JsonSubTypes({
  @JsonSubTypes.Type(value = EchoBody.Request.class, name = "echo"),
  @JsonSubTypes.Type(value = InitBody.Request.class, name = "init"),
})
public sealed interface Body {
  public sealed interface Request extends Body permits InitBody.Request, EchoBody.Request {}

  public sealed interface Response extends Body permits InitBody.Response, EchoBody.Response {}
}
