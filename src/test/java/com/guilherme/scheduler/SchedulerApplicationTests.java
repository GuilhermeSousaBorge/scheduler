package com.guilherme.scheduler;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

// Segredo fixo só para os testes: não é usado em nenhum ambiente real.
@SpringBootTest(properties = "jwt.secret=test-secret-com-pelo-menos-32-bytes-ok")
class SchedulerApplicationTests {

	@Test
	void contextLoads() {
	}

}
