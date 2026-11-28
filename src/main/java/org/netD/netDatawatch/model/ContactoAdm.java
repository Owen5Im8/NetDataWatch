package org.netD.netDatawatch.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
@Data @Entity @NoArgsConstructor @AllArgsConstructor @Builder
@Table(name = "ContactoAdm")
public class ContactoAdm {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_conadm")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "nombre_dom")
    private Dominio dominio;

    @Column(name = "contacto_adm")
    private String contacto;

    @Column(name = "correo_elecadm")
    private String correo;

    @Column(name = "telefono_adm")
    private String telefono;
}
