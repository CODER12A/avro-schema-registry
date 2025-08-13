package com.bootcamp;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.junit.jupiter.api.Test;

// import your producer type:
import com.example.producer.OrderProducer;

@SpringBootTest
@ActiveProfiles("test") // optional but useful if you have test properties
class BootcampApplicationTests {

    // Replace the real OrderProducer with a Mockito mock for tests
    @MockBean
    private OrderProducer orderProducer;

    @Test
    void contextLoads() {
        // nothing to do — context should start without contacting schema-registry
    }
}
