package com.angelampuero.modelos;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="usuarios")
@Getter
@Setter
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message="El nombre de usuario es obligatorio.")
    @Size(min=3, max=15, message="El nombre de usuario debe tener entre 3 y 15 caracteres.")
    @Column(unique = true)
    private String nombreUsuario;

    @NotEmpty(message="La contraseña es obligatoria.")
    @Size(min=8, message="La contraseña debe tener al menos 8 caracteres.")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).+$",
             message = "La contraseña debe incluir al menos una mayúscula, una minúscula y un número.")
    private String contrasena;

    @Transient 
    @NotEmpty(message="La confirmación es obligatoria.")
    private String confirmacionContrasena;

    @NotEmpty(message="El correo es obligatorio.")
    @Email(message="El correo debe ser válido.")
    private String correo;

    @NotEmpty(message="El nombre es obligatorio.")
    @Size(min=3, message="El nombre debe tener al menos 3 caracteres.")
    @Pattern(regexp = "^[a-zA-Z\\s]*$", message = "El nombre no puede contener números.")
    private String nombre;

    @NotEmpty(message="El apellido es obligatorio.")
    @Size(min=3, message="El apellido debe tener al menos 3 caracteres.")
    @Pattern(regexp = "^[a-zA-Z\\s]*$", message = "El apellido no puede contener números.")
    private String apellido;

    @Past(message = "La fecha de nacimiento debe ser una fecha pasada.")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaDeNacimiento;

    @Column(updatable = false)
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;

    public Usuario() {}

    @PrePersist
    protected void onCreate() {
        this.fechaCreacion = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.fechaActualizacion = LocalDateTime.now();
    }
}