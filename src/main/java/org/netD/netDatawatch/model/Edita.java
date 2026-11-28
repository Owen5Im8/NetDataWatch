package org.netD.netDatawatch.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

    @Data @Entity @NoArgsConstructor @AllArgsConstructor @Builder
    @Table(name = "edita")
    public class Edita {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "id_editor")
        private Long id;

        @ManyToOne
        @JoinColumn(name = "id_usua")
        private Usuario usuario;

        @ManyToOne
        @JoinColumn(name = "nombre_dom")
        private Dominio dominio;

        @Column(name = "fecha_act")
        private LocalDateTime fechaAct;
    }
