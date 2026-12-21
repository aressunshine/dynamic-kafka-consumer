package com.bruce.kafka;

import cn.hutool.core.net.NetUtil;
import com.ctrip.framework.apollo.spring.annotation.EnableApolloConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;

import java.util.Scanner;

@Slf4j
@EnableApolloConfig
@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        int port = getPort();
        if (!NetUtil.isUsableLocalPort(port)) {
            System.err.printf("端口%d被占用了，无法启动%n", port);
            System.exit(1);
        }
        ConfigurableApplicationContext run = new SpringApplicationBuilder(DemoApplication.class)
                .properties("server.port=" + port).run(args);
        ConfigurableEnvironment environment = run.getEnvironment();
        String serverPort = environment.getProperty("server.port");
        log.info(">>>>>>>>>>>>>>>>>>>>>>>>>>>>当前服务端口为：{}", serverPort);
        String consumerId = environment.getProperty("kafka.consumer.id");
        log.info(">>>>>>>>>>>>>>>>>>>>>>>>>>>>当前consumerId为：{}", consumerId);
    }

    private static int getPort() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入启动端口：");
        int port;
        while (true) {
            try {
                port = Integer.parseInt(scanner.nextLine());
                return port;
            } catch (NumberFormatException e) {
                log.error("端口号只能为1~65535整数");
            }
        }
    }

}
