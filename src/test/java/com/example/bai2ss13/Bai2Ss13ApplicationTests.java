package com.example.bai2ss13;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "spring.autoconfigure.exclude=" +
                "org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration," +
                "org.springframework.boot.orm.jpa.autoconfigure.HibernateJpaAutoConfiguration"
})
class Bai2Ss13ApplicationTests {

    @Test
    void contextLoads() {
    }

}
