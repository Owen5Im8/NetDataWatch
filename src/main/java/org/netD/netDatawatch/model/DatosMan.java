package org.netD.netDatawatch.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data @Entity @NoArgsConstructor @AllArgsConstructor @Builder
@Table(name = "DatosMan")
public class DatosMan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_datman")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "nombre_dom")
    private Dominio dominio;

    @Column(name = "costo_usd")
    private Float costoUsd;

    @Column(name = "tipo_cam")
    private Float tipoCam;
}
