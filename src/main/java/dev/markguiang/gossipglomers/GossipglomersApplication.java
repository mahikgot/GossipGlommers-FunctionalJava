package dev.markguiang.gossipglomers;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class GossipglomersApplication {

  public static void main(String[] args) {
    ApplicationContext ctx = SpringApplication.run(GossipglomersApplication.class, args);

    Node node = ctx.getBean(Node.class);
    node.listen();
  }
}
