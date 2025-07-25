package org.dromara.broker;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.metrics.buffering.BufferingApplicationStartup;

/**
 * @author polaris
 * @version 1.0.0
 * @create 2025-07-25 10:26
 **/

@EnableDubbo
@SpringBootApplication
public class RuoYiBrokerApplication {
    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(RuoYiBrokerApplication.class);
        application.setApplicationStartup(new BufferingApplicationStartup(2048));
        application.run(args);
        System.out.println("(♥◠‿◠)ﾉﾞ  Broker中心启动成功   ლ(´ڡ`ლ)ﾞ  ");
    }
}
