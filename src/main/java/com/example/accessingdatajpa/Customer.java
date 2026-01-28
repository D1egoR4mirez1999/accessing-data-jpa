package com.example.accessingdatajpa;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * Entidad JPA que representa la tabla Customer en la base de datos.
 * 
 * @Entity: Marca esta clase como una entidad JPA. Spring Data JPA automáticamente
 * creará una tabla llamada "Customer" en la base de datos con columnas que corresponden
 * a los campos de esta clase. Es como decirle a Spring: "Esta clase representa datos
 * que quiero guardar en la base de datos".
 */
@Entity
public class Customer {

    /**
     * @Id: Indica que este campo es la clave primaria de la tabla.
     * Es el identificador único de cada registro (como el DNI de una persona).
     * 
     * @GeneratedValue(strategy = GenerationType.AUTO): Le dice a JPA que genere
     * automáticamente el valor del ID cuando se guarda un nuevo Customer.
     * Spring Boot elegirá la mejor estrategia según la base de datos (H2 en este caso).
     * Es como tener un contador automático: cada vez que guardas un cliente nuevo,
     * se le asigna el siguiente número disponible.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    
    /**
     * Campos que se mapean automáticamente a columnas con el mismo nombre
     * en la tabla de la base de datos (firstName y lastName).
     */
    private String firstName;
    private String lastName;

    /**
     * PREGUNTA 1: ¿Por qué el constructor protegido en la entidad?
     * 
     * RESPUESTA: JPA requiere un constructor sin argumentos (o con acceso protegido)
     * para poder crear instancias de la entidad cuando carga datos desde la base de datos.
     * 
     * - JPA usa reflexión para crear objetos Customer vacíos y luego llenar sus campos
     *   con los datos de la base de datos.
     * - Al ser "protected", evitas que otros desarrolladores lo usen directamente
     *   (deben usar el constructor público con parámetros).
     * - Es como tener una puerta trasera que solo JPA puede usar, mientras que tú
     *   y otros desarrolladores usan la puerta principal (constructor público).
     */
    protected Customer() {}

    public Customer(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    @Override
    public String toString() {
        return String.format(
            "Customer[id=%d, firstName=%s, lastName=%s]",
            id, firstName, lastName
        );
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
}