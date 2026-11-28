package org.netD.netDatawatch.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data @Entity @NoArgsConstructor @AllArgsConstructor @Builder
@Table(name = "Factura")
public class Factura {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_fac")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "clave_cli")
    private Cliente cliente;

    @Column(name = "total_fac")
    private Float totalFac;

    @Column(name = "banco")
    private String banco;

    @Column(name = "monto")
    private String monto;

    @Column(name = "fecha_pag")
    private LocalDate fechaPag;

    @Column(name = "observaciones_pag")
    private String observacionesPag;
}
