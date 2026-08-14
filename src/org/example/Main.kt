package org.example

import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.CommandLineRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Bean

@SpringBootApplication
class Application {
    @Value($$"${someproperty}")
    lateinit var someprop: String

    @Bean
    fun someBean() = CommandLineRunner {
        println(someprop)
    }

}

fun main(args: Array<String>) {
    runApplication<Application>(*args)
}
