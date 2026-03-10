package com.app.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.app.enums.EstadoAlumno;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.*;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@Entity
@Table(name = "alumnos")
public class Alumno {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank(message = "El nombre es obligatorio")
  @Pattern(regexp = "^[a-zA-Z]+$", message = "El nombre solo puede contener letras")
  @Size(max = 70, message = "El nombre no puede tener más de 70 caracteres")
  @Column(nullable = false, length = 70, name = "nombre")
  private String nombre;

  @NotBlank(message = "El apellido es obligatorio")
  @Pattern(regexp = "^[a-zA-Z]+$", message = "El apellido solo puede contener letras")
  @Size(max = 70, message = "El apellido no puede tener más de 70 caracteres")
  @Column(nullable = false, length = 70, name = "apellido")
  private String apellido;

  @NotBlank(message = "El email es obligatorio")
  @Pattern(regexp = "^[A-Za-z0-9+_.-]+@(.+)$", message = "El email debe ser válido")
  @Size(max = 150, message = "El email no puede tener más de 150 caracteres")
  @Column(length = 150, name = "email", nullable = false)
  private String email;

  @NotBlank(message = "El teléfono es obligatorio")
  @Pattern(regexp = "^[0-9]{7,15}$", message = "El teléfono debe contener solo números y tener entre 7 y 15 dígitos")
  @Size(max = 15, message = "El teléfono no puede tener más de 15 caracteres")
  @Column(length = 15, name = "telefono", nullable = false, unique = true)
  private String telefono;

  @NotBlank(message = "La direccion es obligatoria")
  @Size(max = 300, message = "La dirección no puede tener más de 300 caracteres")
  @Column(length = 300, name = "direccion", nullable = false)
  private String direccion;

  @NotBlank(message = "El DNI es obligatorio")
  @Pattern(regexp = "^[0-9]{8}$", message = "El DNI debe contener exactamente 8 dígitos")
  @Size(max = 9, message = "El DNI no puede tener más de 9 caracteres")
  @Column(length = 9, name = "dni", nullable = false, unique = true)
  private String dni;

  @NotBlank(message = "La matrícula es obligatoria")
  @Pattern(regexp = "^[A-Za-z0-9]+$", message = "La matrícula debe contener solo letras y números")
  @Size(max = 20, message = "La matrícula no puede tener más de 20 caracteres")
  @Column(length = 20, name = "matricula", nullable = false, unique = true)
  private String matricula;

  @Enumerated(EnumType.STRING)
  @Column(length = 20, name = "estado", nullable = false)
  private EstadoAlumno estado;

  @NotBlank(message = "La fecha de nacimiento es obligatoria")
  @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "La fecha de nacimiento debe tener el formato YYYY-MM-DD")
  @Column(name = "fecha_nacimiento", nullable = false)
  private LocalDate fechaNacimiento;

  @NotBlank(message = "El género es obligatorio")
  @Pattern(regexp = "^(Masculino|Femenino|Otro)$", message = "El género debe ser 'Masculino', 'Femenino' u 'Otro'")
  @Column(length = 100, name = "genero", nullable = false)
  private String genero;

  @Column(name = "fecha_registro", nullable = false)
  private LocalDateTime fechaRegistro;
  @Column(name = "fecha_actualizacion", nullable = false)
  private LocalDateTime fechaActualizacion;

  @PrePersist
  protected void onCreate() {
    estado = EstadoAlumno.ACTIVO;
    fechaRegistro = LocalDateTime.now();
    fechaActualizacion = LocalDateTime.now();
  }

  @PreUpdate
  protected void onUpdate() {
    fechaActualizacion = LocalDateTime.now();
  }

  // Cambio de Estados
  @SuppressWarnings("exports")
  public void cambiarEstado(EstadoAlumno estadoAlumno) {
    this.estado = estadoAlumno;
  }

}
