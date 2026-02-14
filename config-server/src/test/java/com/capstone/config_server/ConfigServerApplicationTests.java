package com.capstone.config_server;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Disabled("Config Server should not clone git repo in tests")
class ConfigServerApplicationTests {

	@Test
	void contextLoads() {
	}

}
