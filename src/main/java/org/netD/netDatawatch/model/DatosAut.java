package org.netD.netDatawatch.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data @Entity @NoArgsConstructor @AllArgsConstructor @Builder
@Table(name = "DatosAut")
public class DatosAut {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_dataut")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "nombre_dom")
    private Dominio dominio;

    @Column(name = "iva")
    private Float iva;

    @Column(name = "total_usd")
    private Float totalUsd;

    @Column(name = "total_mn")
    private Float totalMn;
}
