/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico1_BryanCarvajal.demo.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 *
 * @author bryan
 */

@Entity
@Table(name = "queja")
public class Queja {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "nombre_cliente")
    private String nombreCliente;
    
    private String email;
    
    private String telefono;
    
    @Enumerated(EnumType.STRING)
    private TipoQueja tipo = TipoQueja.CONSULTA;
    
    private String asunto;
    
    @Column(columnDefinition = "TEXT", nullable = false)
    private String mensaje;
    
    private Boolean tratado = false;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    // Constructor
    public Queja() {
        this.createdAt = LocalDateTime.now();
    }
    
    public Queja(String nombreCliente, String email, String telefono, 
                 TipoQueja tipo, String asunto, String mensaje) {
        this();
        this.nombreCliente = nombreCliente;
        this.email = email;
        this.telefono = telefono;
        this.tipo = tipo;
        this.asunto = asunto;
        this.mensaje = mensaje;
    }
    
    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNombreCliente() { return nombreCliente; }
    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    
    public TipoQueja getTipo() { return tipo; }
    public void setTipo(TipoQueja tipo) { this.tipo = tipo; }
    
    public String getAsunto() { return asunto; }
    public void setAsunto(String asunto) { this.asunto = asunto; }
    
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    
    public Boolean getTratado() { return tratado; }
    public void setTratado(Boolean tratado) { this.tratado = tratado; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    @Override
    public String toString() {
        return "Queja{" + "id=" + id + ", nombreCliente=" + nombreCliente + ", tipo=" + tipo + '}';
    }
}