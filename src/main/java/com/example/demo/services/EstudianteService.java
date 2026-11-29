package com.example.demo.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.exceptions.NoEncontradoException;
import com.example.demo.exceptions.ReglaNegocioException;
import com.example.demo.models.Estudiante;
import com.example.demo.repositories.IEstudianteRepository;

@Service
public class EstudianteService {

    @Autowired
    private IEstudianteRepository estudianteRepository;

    public Estudiante crear(Estudiante estudiante) {
        // el id lo genera la base, asi que se ignora si lo envian
        estudiante.setId(null);
        validarCampos(estudiante);

        // Regla 1: no se crean dos estudiantes con el mismo documento
        if (estudianteRepository.existsByDocumento(estudiante.getDocumento())) {
            throw new ReglaNegocioException(
                    "Ya existe un estudiante con el documento " + estudiante.getDocumento());
        }
        return estudianteRepository.save(estudiante);
    }

    public List<Estudiante> listar() {
        List<Estudiante> estudiantes = new ArrayList<>();
        estudianteRepository.findAll().forEach(estudiantes::add);
        return estudiantes;
    }

    public Estudiante actualizar(Estudiante estudiante) {
        // Regla 2: no se actualiza un estudiante si ese id no existe
        if (estudiante.getId() == null || !estudianteRepository.existsById(estudiante.getId())) {
            throw new NoEncontradoException(
                    "No existe un estudiante con el id " + estudiante.getId());
        }
        validarCampos(estudiante);

        // el documento nuevo tampoco puede ser el de otro estudiante
        if (estudianteRepository.existsByDocumentoAndIdNot(estudiante.getDocumento(), estudiante.getId())) {
            throw new ReglaNegocioException(
                    "Ya existe otro estudiante con el documento " + estudiante.getDocumento());
        }
        return estudianteRepository.save(estudiante);
    }

    public void eliminar(Long id) {
        // Regla 3: no se elimina un estudiante si ese id no existe
        if (!estudianteRepository.existsById(id)) {
            throw new NoEncontradoException("No existe un estudiante con el id " + id);
        }
        estudianteRepository.deleteById(id);
    }

    // Bonus: longitud definida para cada campo
    private void validarCampos(Estudiante e) {
        String documento = e.getDocumento();
        if (documento == null || !documento.matches("\\d{6,15}")) {
            throw new ReglaNegocioException(
                    "El documento es obligatorio y debe tener entre 6 y 15 numeros");
        }

        String nombres = e.getNombres();
        if (nombres == null || nombres.isBlank() || nombres.length() > 50) {
            throw new ReglaNegocioException(
                    "Los nombres son obligatorios y deben tener maximo 50 caracteres");
        }

        if (e.getApellidos() != null && e.getApellidos().length() > 50) {
            throw new ReglaNegocioException("Los apellidos deben tener maximo 50 caracteres");
        }

        String correo = e.getCorreo();
        if (correo != null && (correo.length() > 100 || !correo.contains("@"))) {
            throw new ReglaNegocioException(
                    "El correo debe tener @ y maximo 100 caracteres");
        }

        Integer semestre = e.getSemestre();
        if (semestre != null && (semestre < 1 || semestre > 10)) {
            throw new ReglaNegocioException("El semestre debe estar entre 1 y 10");
        }
    }
}
