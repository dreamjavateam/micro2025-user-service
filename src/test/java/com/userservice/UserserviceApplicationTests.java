package com.userservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "eureka.client.enabled=false",
        "spring.cloud.discovery.enabled=false"
})
public class UserserviceApplicationTests {

    @Test
    void contextLoads() {
        // This will test if the Spring ApplicationContext loads successfully
    }

}
