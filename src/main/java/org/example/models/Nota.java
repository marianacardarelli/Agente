package org.example.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Data
@Entity
@Table(name = "nota")
public class Nota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "asignatura", nullable = false, length = 80)
    private String asignatura;

    @Column(name = "calificacion", nullable = false)
    private Double calificacion;

    // MUCHAS notas pertenecen a UN alumno (lado propietario: tiene la FK)
    @ManyToOne(
            fetch = FetchType.EAGER,
            optional = false,
            cascade = CascadeType.PERSIST)
    @JoinColumn(name = "alumno_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Alumno alumno;
}
