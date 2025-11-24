package dev.markguiang.gossipglomers;

import org.springframework.context.annotation.Bean;
import tools.jackson.core.StreamWriteFeature;
import tools.jackson.core.json.JsonFactory;
import tools.jackson.databind.ObjectMapper;

import java.util.Scanner;

@org.springframework.context.annotation.Configuration
public class Configuration {
  @Bean
  public Scanner scanner() {
    return new Scanner(System.in);
  }

  @Bean
  public ObjectMapper objectMapper() {
    return new ObjectMapper(JsonFactory.builder().disable(StreamWriteFeature.AUTO_CLOSE_TARGET).build());
  }
}
