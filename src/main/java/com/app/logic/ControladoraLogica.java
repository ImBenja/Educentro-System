package com.app.logic;

import java.util.List;

import com.app.model.Alumno;
import com.app.persistencia.ControladoraPersistencia;

public class ControladoraLogica {
  ControladoraPersistencia controladoraPersistencia = new ControladoraPersistencia();

  public void crearAlumno(Alumno alumno) {
    controladoraPersistencia.crearAlumno(alumno);
  }

  public List<Alumno> traerAlumnos() {
    return controladoraPersistencia.traerAlumnos();
  }
}
