package com.todolist.todoivanalmaraz.model;  // Ubicación lógica de la clase dentro del proyecto

// Importaciones para lo que será utilizado en el script
import jakarta.persistence.*;
import java.time.LocalDateTime;
//----------------------------------------

@Entity //"Hibernate debe tratar esta clase como una tabla real en la base de datos"
@Table(name = "tasks") //Definir explicitamente el nombre de la tabla


public class Task {
//Definición de la estructura de la tabla dentro de la clase.

    @Id //Clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Hibernate genera el ID automaticamente con AUTOINCREMENT
    private Long id;

    private String titulo;

    private String descripcion;

    @Enumerated(EnumType.STRING)
    private Status status;

    private LocalDateTime fechaLimite;

    @Column(name = "created_at") //Definición del nombre de la columna dentro de la BD
    private LocalDateTime createdAt;//Definición del nombre de la columna dentro de el script

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;


    public Task() {} //Constructor vacío, obligatorio para JPA

    public Task(String titulo, String descripcion, Status status, LocalDateTime fechaLimite) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.status = status;
        this.fechaLimite = fechaLimite;

    }

    @PrePersist
    protected void onCreate(){
        this.updatedAt = LocalDateTime.now();
        this.createdAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate (){
        this.updatedAt = LocalDateTime.now();
    }



    // --------------------------------------  Zona de Getters y Setters.

    // --- Getters ---
    public Long getId() { return id; }

    public String getTitulo() { return titulo; }

    public String getDescripcion() { return descripcion; }

    public Status getStatus() { return status; }

    public LocalDateTime getFechaLimite() { return fechaLimite; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }

    // --- Setters ---
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public void setStatus(Status status) { this.status = status; }

    public void setFechaLimite(LocalDateTime fechaLimite) { this.fechaLimite = fechaLimite; }
}


}
// Hasta aquí realicé:
// La definición de una tabla real
//Estructura interna de mis datos
//Una clase que Hibernate puede persistir
//Un modelo que usará mi servicio
//Un contrato que usará mi controller
