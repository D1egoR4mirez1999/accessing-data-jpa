package com.example.accessingdatajpa;

import java.util.List;
import java.util.Optional;
import org.springframework.data.repository.CrudRepository;

/**
 * Repositorio que extiende CrudRepository para operaciones CRUD básicas.
 * 
 * CrudRepository<Customer, Long> significa:
 * - Customer: el tipo de entidad con la que trabaja
 * - Long: el tipo del ID de la entidad
 * 
 * Al extender CrudRepository, automáticamente obtienes métodos como:
 * - save(entity): guardar o actualizar
 * - findById(id): buscar por ID
 * - findAll(): obtener todos
 * - delete(entity): eliminar
 * - count(): contar registros
 * 
 * ¡Lo increíble es que NO necesitas implementar estos métodos!
 * Spring Data JPA crea la implementación automáticamente en tiempo de ejecución.
 */
public interface CustomerRepository extends CrudRepository<Customer, Long> {
    
    /**
     * PREGUNTA 2: ¿Cómo sabe Spring qué consulta generar para findByLastName()?
     * 
     * RESPUESTA: Spring Data JPA usa "Query Methods" - analiza el nombre del método
     * y genera automáticamente la consulta SQL correspondiente.
     * 
     * El patrón es: findBy + NombreCampo + (condiciones opcionales)
     * 
     * Para findByLastName(String lastName):
     * 1. Spring ve "findBy" → sabe que es una búsqueda
     * 2. Ve "LastName" → busca un campo llamado "lastName" (case-insensitive)
     * 3. El parámetro String lastName → se usa como valor para la condición WHERE
     * 
     * Spring genera automáticamente: SELECT * FROM Customer WHERE lastName = ?
     * 
     * Reglas de nomenclatura:
     * - findByLastName → WHERE lastName = ?
     * - findByFirstNameAndLastName → WHERE firstName = ? AND lastName = ?
     * - findByLastNameOrderByFirstName → WHERE lastName = ? ORDER BY firstName
     * 
     * Es como tener un asistente que entiende tu intención solo por el nombre
     * del método y escribe el SQL por ti.
     */
    List<Customer> findByLastName(String lastName);
    
    /**
     * Nota: findById ya viene de CrudRepository, pero puedes sobrescribirlo
     * si necesitas un comportamiento específico. En este caso, retorna Optional
     * que es más seguro que el método original (evita NullPointerException).
     */
    Optional<Customer> findById(Long id);
}
