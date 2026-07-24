package com.languageiaapp.dev;

import com.languageiaapp.dev.config.TestcontainersConfig;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@SpringBootTest
@Import(TestcontainersConfig.class)
class DevApplicationTests {

	@Test
	void contextLoads() {
	}

}
