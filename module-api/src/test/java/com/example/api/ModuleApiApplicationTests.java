package com.example.api;

import com.example.common.StringTextFixture;

import org.junit.jupiter.api.Assertions;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ModuleApiApplicationTests {

	@Test
	void textFixturesTest() {
		String result = StringTextFixture.testGreeting("홍길동");
		System.out.println(result);

		Assertions.assertTrue(result.startsWith("[TEST]"));
	}
}
