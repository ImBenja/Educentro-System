package com.app.persistencia;

import java.util.List;

import com.app.model.Alumno;

public class ControladoraPersistencia {
  AlumnoJpaController alumnoJpaController = new AlumnoJpaController();

  public void crearAlumno(Alumno alumno) {
    alumnoJpaController.create(alumno);
  }

  public List<Alumno> traerAlumnos() {
    return alumnoJpaController.findAlumnoEntities();
  }
}
