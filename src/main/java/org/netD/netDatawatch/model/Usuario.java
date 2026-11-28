package org.netD.netDatawatch.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "Usuario")
public class Usuario
{
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    @Column(name = "id_usa")
    private Long id;

    @Column(name = "nom_usa")
    private String nombre;

    @Column(name = "contra_usa")
    private String contra;

    @Column(name = "tipo")
    private String tipo;

}