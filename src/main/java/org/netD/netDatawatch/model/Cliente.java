package org.netD.netDatawatch.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @Entity @NoArgsConstructor @AllArgsConstructor @Builder
@Table(name = "Cliente")
public class Cliente {
    @Id
    @Column(name = "clave_cli")
    private String clave;

    @Column(name = "nombre_cli")
    private String nombre;

    @Column(name = "telefono_cli")
    private String telefono;
}