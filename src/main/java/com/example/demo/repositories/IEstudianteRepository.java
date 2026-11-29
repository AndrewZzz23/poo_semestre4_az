package com.example.demo.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.Estudiante;

@Repository
public interface IEstudianteRepository extends CrudRepository<Estudiante, Long> {

    // Spring arma la consulta a partir del nombre del metodo:
    // SELECT COUNT(*) > 0 FROM estudiante WHERE documento = ?
    boolean existsByDocumento(String documento);

    // Igual, pero ignorando al propio estudiante (sirve al actualizar)
    boolean existsByDocumentoAndIdNot(String documento, Long id);
}
