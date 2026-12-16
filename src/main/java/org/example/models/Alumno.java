package org.example.models;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "alumno")
public class Alumno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "nombre", nullable = false, length = 80)
    private String nombre;

    // UN alumno tiene MUCHAS notas (lado inverso de la relación)
    @OneToMany(mappedBy = "alumno",
            fetch = FetchType.EAGER,
            cascade = CascadeType.PERSIST)
    private List<Nota> notas = new ArrayList<>();
}
