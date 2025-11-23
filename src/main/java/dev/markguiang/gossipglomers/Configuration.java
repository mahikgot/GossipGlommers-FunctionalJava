package dev.markguiang.gossipglomers;

import org.springframework.context.annotation.Bean;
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
    return new ObjectMapper();
  }
}
