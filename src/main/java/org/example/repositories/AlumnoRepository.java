package org.example.repositories;
import org.example.models.Alumno;
import org.hibernate.SessionFactory;
import java.util.List;

public class AlumnoRepository {

    private final SessionFactory sessionFactory;

    public AlumnoRepository(SessionFactory sf) {
        this.sessionFactory = sf;
    }

    /**
     * Guarda un alumno nuevo (INSERT al hacer commit).
     * Sus notas se guardan también por el cascade PERSIST.
     * Requiere una transacción activa.
     */
    public Alumno save(Alumno alumno) {
        this.sessionFactory.getCurrentSession()
                .persist(alumno);
        return alumno;
    }

    /**
     * Devuelve todos los alumnos, ordenados por nombre.
     * Sus notas vienen cargadas (EAGER).
     * Requiere una transacción activa.
     */
    public List<Alumno> findAll() {
        return this.sessionFactory.getCurrentSession()
                .createQuery("""
                        FROM Alumno a
                        ORDER BY a.nombre ASC
                        """, Alumno.class)
                .getResultList();
    }

    /**
     * Busca los alumnos cuyo nombre contiene el texto indicado,
     * sin distinguir mayúsculas, ordenados por nombre.
     * Requiere una transacción activa.
     */
    public List<Alumno> findByNombre(String nombre) {
        return this.sessionFactory.getCurrentSession()
                .createQuery("""
                        FROM Alumno a
                        WHERE lower(a.nombre) LIKE lower(:patron)
                        ORDER BY a.nombre ASC
                        """, Alumno.class)
                .setParameter("patron", "%" + nombre + "%")
                .getResultList();
    }
}