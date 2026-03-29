package alvitogamestore.aop;

import alvitogamestore.aop.service.HelloService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class HelloServiceTest {
    @Autowired
    HelloService helloService;

    @Test
    void helloService() {
        Assertions.assertEquals("Hello Alvito", helloService.hello("Alvito"));
        Assertions.assertEquals("Bye Alvito", helloService.bye("Alvito"));
        Assertions.assertEquals("Testing...", helloService.test());
        Assertions.assertEquals("Hello Muhammad Alvito", helloService.hello("Muhammad", "Alvito"));
    }
}
