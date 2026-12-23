package com.caro.recuperardocientospesitos;

import org.springframework.boot.SpringApplication;

// Es una anotacion de conveniencia que agrega todo lo siguiente
//@Configuarcion: Etiqueta la clase como fuente de definiciones de bean para el contexto de la aplicacion
// @EnableAutoConfiguration. Le indica a springboot que comience a agregar beans segun la configuracion de classpath
//@ComponentScan: Le dice a Spring que busque otros componentes , configuraciones y seervicios en el com/example paquete, lo que p[ermite encontar los controladores

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RecuperardocientospesitosApplication {

	public static void main(String[] args) {
		SpringApplication.run(RecuperardocientospesitosApplication.class, args);
	}

}
