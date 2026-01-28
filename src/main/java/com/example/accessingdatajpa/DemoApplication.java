package com.example.accessingdatajpa;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.context.annotation.Bean;

/**
 * PREGUNTA 3: ¿Qué hace @SpringBootApplication?
 * 
 * RESPUESTA: @SpringBootApplication es una anotación "conveniencia" que combina tres
 * anotaciones importantes:
 * 
 * 1. @Configuration: Marca esta clase como fuente de definiciones de beans.
 *    Le dice a Spring: "Aquí hay configuración que debes leer".
 * 
 * 2. @EnableAutoConfiguration: Activa la configuración automática de Spring Boot.
 *    Spring Boot detecta las dependencias en tu classpath (como spring-data-jpa, h2)
 *    y configura automáticamente todo lo necesario. Es como tener un asistente
 *    que ve que tienes JPA y H2, y automáticamente configura la conexión a la BD,
 *    el EntityManager, etc. sin que tengas que escribir XML o código de configuración.
 * 
 * 3. @ComponentScan: Le dice a Spring que busque componentes, servicios, repositorios
 *    y controladores en el paquete actual y sus subpaquetes. Así encuentra automáticamente
 *    tu CustomerRepository y lo registra como un bean.
 * 
 * En resumen: @SpringBootApplication le dice a Spring "configúrate automáticamente
 * y busca todos mis componentes en este paquete".
 */
@SpringBootApplication
public class DemoApplication {

	private static final Logger logger = LoggerFactory.getLogger(DemoApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	/**
	 * @Bean: Registra este método como un bean de Spring.
	 * Cuando Spring ve @Bean, ejecuta el método y guarda el resultado
	 * (en este caso, un CommandLineRunner) en su contenedor de beans.
	 * 
	 * CommandLineRunner: Es una interfaz funcional que permite ejecutar código
	 * después de que Spring Boot termine de inicializar toda la aplicación.
	 * 
	 * ¿Por qué es útil aquí?
	 * - Necesitas que Spring haya terminado de configurar JPA y la base de datos
	 * - Necesitas que el CustomerRepository ya esté disponible como bean
	 * - Quieres ejecutar código de prueba/demostración al iniciar la app
	 * 
	 * El parámetro CustomerRepository repository: Spring inyecta automáticamente
	 * el repositorio aquí (Dependency Injection). No necesitas crearlo manualmente.
	 * 
	 * PREGUNTA 4: ¿Por qué H2 es útil para este tutorial?
	 * 
	 * RESPUESTA: H2 es una base de datos en memoria (in-memory database):
	 * 
	 * 1. No requiere instalación: No necesitas instalar MySQL, PostgreSQL, etc.
	 *    H2 viene como dependencia y se ejecuta dentro de tu aplicación Java.
	 * 
	 * 2. Perfecta para desarrollo y pruebas: Los datos se crean cuando la app inicia
	 *    y se pierden cuando la app termina. Es ideal para aprender y hacer pruebas
	 *    sin preocuparte por limpiar datos o configurar servidores de BD.
	 * 
	 * 3. Configuración automática: Spring Boot detecta H2 y configura todo automáticamente.
	 *    No necesitas archivos de configuración complejos.
	 * 
	 * 4. Rápida: Al estar en memoria, es muy rápida para operaciones simples.
	 * 
	 * Es como tener un cuaderno de notas temporal: perfecto para escribir y borrar
	 * sin preocuparte, pero no para guardar información permanente.
	 */
	@Bean
    public CommandLineRunner demo(CustomerRepository repository) {
        return (args) -> {
            /**
             * Demostración de operaciones CRUD con Spring Data JPA:
             * 
             * 1. SAVE: Guarda nuevos clientes en la base de datos.
             *    repository.save() puede crear (INSERT) o actualizar (UPDATE) según
             *    si el objeto tiene ID o no. Como estos Customer son nuevos (sin ID),
             *    JPA los inserta en la tabla.
             */
            // save a few customers
            repository.save(new Customer("Jack", "Bauer"));
            repository.save(new Customer("Chloe", "O'Brian"));
            repository.save(new Customer("Kim", "Bauer"));
            repository.save(new Customer("David", "Palmer"));
            repository.save(new Customer("Michelle", "Dessler"));

            /**
             * 2. FIND ALL: Obtiene todos los registros de la tabla Customer.
             *    findAll() viene de CrudRepository y retorna un Iterable<Customer>.
             *    Usamos forEach para iterar sobre los resultados.
             */
            // fetch all customers
            logger.info("Customers found with findAll():");
            logger.info("-------------------------------");
            repository.findAll().forEach(customer -> {
                logger.info(customer.toString());
            });
            logger.info("");

            /**
             * 3. FIND BY ID: Busca un cliente específico por su ID.
             *    findById() retorna Optional<Customer> para manejar el caso
             *    donde no existe un cliente con ese ID (evita NullPointerException).
             *    Optional es como una caja que puede contener un Customer o estar vacía.
             */
            // fetch an individual customer by ID
            Optional<Customer> customer = repository.findById(1L);
            logger.info("Customer found with findById(1L):");
            logger.info("--------------------------------");
            logger.info(customer.toString());
            logger.info("");

            /**
             * 4. FIND BY LAST NAME: Usa el método personalizado que definimos.
             *    Spring Data JPA genera automáticamente la consulta SQL:
             *    SELECT * FROM Customer WHERE lastName = 'Bauer'
             *    y retorna una List<Customer> con todos los que coinciden.
             */
            // fetch customers by last name
            logger.info("Customer found with findByLastName('Bauer'):");
            logger.info("--------------------------------------------");
            repository.findByLastName("Bauer").forEach(bauer -> {
                logger.info(bauer.toString());
            });
            logger.info("");
        };
    }
}
