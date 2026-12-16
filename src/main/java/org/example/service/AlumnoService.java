package org.example.service;

import org.example.models.Alumno;
import org.example.models.Nota;
import org.example.repositories.AlumnoRepository;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

public class AlumnoService {

    private final SessionFactory sf;
    private final AlumnoRepository alumnoRepo;

    public AlumnoService(SessionFactory sf, AlumnoRepository alumnoRepository) {
        this.sf = sf;
        this.alumnoRepo = alumnoRepository;
    }

    /**
     * Devuelve todos los alumnos con sus notas.
     */
    public List<Alumno> listarAlumnos() {
        Transaction tx = sf.getCurrentSession().beginTransaction();
        try {
            List<Alumno> alumnos = alumnoRepo.findAll();
            tx.commit();
            return alumnos;
        } catch (RuntimeException e) {
            tx.rollback();
            throw e;
        }
    }

    /**
     * Busca los alumnos cuyo nombre contiene el texto indicado.
     * Devuelve una lista vacía si no hay ninguno.
     */
    public List<Alumno> buscarPorNombre(String nombre) {
        // 1. Validación
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre a buscar es obligatorio");
        }
        // 2. Transacción
        Transaction tx = sf.getCurrentSession().beginTransaction();
        try {
            List<Alumno> alumnos = alumnoRepo.findByNombre(nombre.trim());
            tx.commit();
            return alumnos;
        } catch (RuntimeException e) {
            tx.rollback();
            throw e;
        }
    }

    /**
     * Inserta 4 alumnos de prueba con sus notas, solo si la tabla está vacía.
     * Así, si el programa se ejecuta dos veces, no se duplican.
     */
    public void cargarDatosDePrueba() {
        Transaction tx = sf.getCurrentSession().beginTransaction();
        try {
            // Si ya hay alumnos, no se inserta nada
            if (!alumnoRepo.findAll().isEmpty()) {
                tx.commit();
                return;
            }

            Alumno ana = nuevoAlumno("Ana García");
            agregarNota(ana, "Programación", 8.5);
            agregarNota(ana, "Bases de Datos", 7.0);
            agregarNota(ana, "Acceso a Datos", 9.0);

            Alumno luis = nuevoAlumno("Luis Pérez");
            agregarNota(luis, "Programación", 6.0);
            agregarNota(luis, "Bases de Datos", 5.5);

            Alumno marta = nuevoAlumno("Marta López");
            agregarNota(marta, "Programación", 9.5);
            agregarNota(marta, "Acceso a Datos", 8.0);

            Alumno javier = nuevoAlumno("Javier Ruiz");
            agregarNota(javier, "Bases de Datos", 4.5);
            agregarNota(javier, "Acceso a Datos", 6.5);
            agregarNota(javier, "Interfaces", 7.5);

            // Un save por alumno: sus notas se guardan solas (cascade PERSIST)
            alumnoRepo.save(ana);
            alumnoRepo.save(luis);
            alumnoRepo.save(marta);
            alumnoRepo.save(javier);

            tx.commit();
        } catch (RuntimeException e) {
            tx.rollback();
            throw e;
        }
    }

    /**
     * Crea un alumno nuevo (todavía sin guardar) con el nombre indicado.
     */
    private Alumno nuevoAlumno(String nombre) {
        Alumno alumno = new Alumno();
        alumno.setNombre(nombre);
        return alumno;
    }

    /**
     * Crea una nota y la relaciona con el alumno por los DOS lados.
     */
    private void agregarNota(Alumno alumno, String asignatura, Double calificacion) {
        Nota nota = new Nota();
        nota.setAsignatura(asignatura);
        nota.setCalificacion(calificacion);
        nota.setAlumno(alumno);          // lado propietario → rellena alumno_id
        alumno.getNotas().add(nota);     // lado inverso → la lista en Java (activa el cascade)
    }
}