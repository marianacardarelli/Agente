package org.example;

import org.example.models.Alumno;
import org.example.models.Nota;
import org.example.repositories.AlumnoRepository;
import org.example.service.AlumnoService;
import org.hibernate.SessionFactory;

import java.util.List;

public class Main {
    static void main() {
        // 1. Montar las piezas
        SessionFactory sf = SessionFactoryProvider.getSessionFactory();
        AlumnoRepository alumnoRepo = new AlumnoRepository(sf);
        AlumnoService alumnoService = new AlumnoService(sf, alumnoRepo);

        // 2. Datos de prueba (solo se insertan si la tabla está vacía)
        alumnoService.cargarDatosDePrueba();

        // 3. Listar todos los alumnos con sus notas
        System.out.println("===== TODOS LOS ALUMNOS =====");
        List<Alumno> alumnos = alumnoService.listarAlumnos();
        for (Alumno alumno : alumnos) {
            imprimirAlumno(alumno);
        }

        // 4. Buscar por nombre
        System.out.println("===== BUSCAR 'ana' =====");
        List<Alumno> encontrados = alumnoService.buscarPorNombre("ana");
        for (Alumno alumno : encontrados) {
            imprimirAlumno(alumno);
        }

        System.out.println("===== BUSCAR 'pedro' (no existe) =====");
        List<Alumno> ninguno = alumnoService.buscarPorNombre("pedro");
        if (ninguno.isEmpty()) {
            System.out.println("No se ha encontrado ningún alumno");
        }

        // 5. Cerrar la SessionFactory
        sf.close();
    }

    /**
     * Imprime un alumno con todas sus notas.
     */
    private static void imprimirAlumno(Alumno alumno) {
        System.out.println(alumno.getNombre() + " (id " + alumno.getId() + ")");
        for (Nota nota : alumno.getNotas()) {
            System.out.println("   " + nota.getAsignatura() + ": " + nota.getCalificacion());
        }
    }
}