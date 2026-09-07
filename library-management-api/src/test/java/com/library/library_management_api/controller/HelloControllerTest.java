package com.library.library_management_api.controller;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class HelloControllerTest {

    private final HelloController helloController = new HelloController();

    @Test
    void testHelloReturnsExpectedGreetingMessage() {
        String result = helloController.hello();
        assertThat(result).isEqualTo("Hello from library management API");
    }
}