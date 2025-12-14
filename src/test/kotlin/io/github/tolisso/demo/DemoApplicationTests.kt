package io.github.tolisso.demo

import io.github.tolisso.demo.controller.AuthenticationRequest
import io.github.tolisso.demo.controller.AuthenticationResponse
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.boot.resttestclient.TestRestTemplate
import org.springframework.boot.resttestclient.postForEntity
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.web.server.LocalServerPort
import org.springframework.http.HttpEntity
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpStatus

@SpringBootTest(
	webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
)
class DemoApplicationTests {

	@LocalServerPort
	private val port: Int = 0

	val restTemplate: TestRestTemplate = TestRestTemplate()

	@Test
	fun contextLoads() {
		TestRestTemplate()
		val res = restTemplate.postForEntity(
			"http://localhost:$port/api/auth/login",
			AuthenticationRequest(1L, false),
			AuthenticationResponse::class.java
		)
		assertThat(res.statusCode).isEqualTo(HttpStatus.OK)
		println(res.body?.token)

		val res2 = restTemplate.postForEntity<Unit>(
			"http://localhost:$port/api/main",
			HttpEntity("{}", HttpHeaders().apply {
				set("Authorization", "Bearer ${res.body?.token}")
			})
		)

		assertThat(res2.statusCode).isEqualTo(HttpStatus.OK)
	}

}
