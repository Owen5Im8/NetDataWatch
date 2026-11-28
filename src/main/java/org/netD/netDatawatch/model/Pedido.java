package org.netD.netDatawatch.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data @Entity @NoArgsConstructor @AllArgsConstructor @Builder
@Table(name = "Pedido")
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pedido")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "nombre_dom")
    private Dominio dominio;

    @Column(name = "ultimo_ped")
    private String ultimoPed;

    @Column(name = "ultima_fac")
    private String ultimaFac;

    @Column(name = "fecha_fac")
    private LocalDate fechaFac;

    @Column(name = "monto_sivap")
    private Float montoSivap;

    @Column(name = "total_ped")
    private Float totalPed;

    @Column(name = "razon_soc")
    private String razonSoc;
}
