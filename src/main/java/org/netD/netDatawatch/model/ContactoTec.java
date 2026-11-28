package org.netD.netDatawatch.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
@Data @Entity @NoArgsConstructor @AllArgsConstructor @Builder
@Table(name = "ContactoTec")
public class ContactoTec {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_contec")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "nombre_dom")
    private Dominio dominio;

    @Column(name = "contacto_tec")
    private String contacto;

    @Column(name = "correo_electec")
    private String correo;

    @Column(name = "telefono_tec")
    private String telefono;
}
