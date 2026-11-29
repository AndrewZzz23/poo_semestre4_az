package com.example.demo.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Estudiante {

    // Lo genera la base de datos. No se envia al crear. Ejemplo: 1
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Documento del estudiante. No se puede repetir. Ejemplo: "1002003001"
    @Column(nullable = false, unique = true, length = 15)
    private String documento;

    // Nombres del estudiante. Ejemplo: "Ana"
    @Column(nullable = false, length = 50)
    private String nombres;

    // Apellidos del estudiante. Ejemplo: "Gomez Ruiz"
    @Column(length = 50)
    private String apellidos;

    // Correo institucional o personal. Ejemplo: "ana.gomez@ut.edu.co"
    @Column(length = 100)
    private String correo;

    // Semestre que cursa, de 1 a 10. Ejemplo: 4
    private Integer semestre;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Integer getSemestre() {
        return semestre;
    }

    public void setSemestre(Integer semestre) {
        this.semestre = semestre;
    }
}
