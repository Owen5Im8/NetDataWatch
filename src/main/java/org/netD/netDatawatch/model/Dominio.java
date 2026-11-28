package org.netD.netDatawatch.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data @Entity @NoArgsConstructor @AllArgsConstructor @Builder
@Table(name = "Dominio")
public class Dominio {
    @Id
    @Column(name = "nombre_dom")
    private String nombreDom;

    @ManyToOne
    @JoinColumn(name = "clave_cli")
    private Cliente cliente;

    @Column(name = "registrante_dom")
    private String registrante;

    @Column(name = "vencimiento_dom")
    private LocalDate vencimiento;

    @Column(name = "servidor")
    private String servidor;

    @Column(name = "cant_cuentas")
    private Integer cantCuentas;

    @Column(name = "usuario")
    private String usuario;

    @Column(name = "contrasena")
    private String contrasena;

    @Column(name = "observaciones_dom")
    private String observaciones;
}
