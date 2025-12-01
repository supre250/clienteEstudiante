import service.EstidianteService;
import service.EstuadianteServiceImplementService;
import service.Estudiantes;
import service.Notas;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        EstidianteService service = new EstuadianteServiceImplementService().getEstuadianteServiceImplementPort();

        String nombre, apellido, correo, direccion, telefono;
        Long id, idBuscar;
        int opcion;
        double n1, n2, n3, examen;

        do {
            System.out.println("Sistema de Gestión de Estudiante");
            System.out.println("1. Crear Estudiante");
            System.out.println("2. Ingresa Notas");
            System.out.println("3. Listar estudiantes");
            System.out.println("4. Buscar por Id");
            System.out.println("Selecciones una opción");
            opcion = Integer.parseInt(br.readLine());

            switch (opcion) {
                case 1:
                    System.out.println("Ingrese el nombre del estudiante");
                    nombre = br.readLine();
                    System.out.println("Ingrese el apellido del estudiante");
                    apellido = br.readLine();
                    System.out.println("Ingrese el correo del estudiante");
                    correo = br.readLine();
                    System.out.println("Ingrese el direccion del estudiante");
                    direccion = br.readLine();
                    System.out.println("Ingrese el telefono del estudiante");
                    telefono = br.readLine();

                    Estudiantes estudiante = new Estudiantes();
                    estudiante.setNombre(nombre);
                    estudiante.setApellido(apellido);
                    estudiante.setCorreo(correo);
                    estudiante.setDirección(direccion);
                    estudiante.setTelefono(telefono);

                    Estudiantes registrado = service.estudiante(estudiante);
                    System.out.println("Estudiante Registrado con ID " + registrado.getIdEstudiante());
                    break;

                case 2:
                    System.out.println("Ingrese el id del estudiante");
                    id = Long.parseLong(br.readLine());
                    System.out.println("Ingrese la nota 1");
                    n1 = Double.parseDouble(br.readLine());
                    System.out.println("Ingrese la nota 2");
                    n2 = Double.parseDouble(br.readLine());
                    System.out.println("Ingrese la nota 3");
                    n3 = Double.parseDouble(br.readLine());
                    System.out.println("Ingrese el Examen");
                    examen = Double.parseDouble(br.readLine());

                    Notas promedio = service.calcularNotas(id, n1, n2, n3, examen);
                    System.out.printf("Promedio: %.2f\n", promedio.getPromedio());
                    System.out.println("Estado: " + promedio.getEstado());
                    break;

                case 3:
                    List<Estudiantes> estudiantes = service.listar();
                    System.out.println("\n Lista de Estudiantes ");
                    for (Estudiantes e : estudiantes) {
                        System.out.println("Id Estudiante " + e.getIdEstudiante());
                        System.out.println("Nombre Estudiante " + e.getNombre());
                        System.out.println("Apellido Estudiante " + e.getApellido());
                        System.out.println("Correo del Estudiante " + e.getCorreo());
                        System.out.println("Dirección del Estudiante " + e.getDirección());
                        System.out.println("Teléfono del Estudiante " + e.getTelefono());
                    }
                    break;

                case 4:
                    System.out.println("Ingrese el id del estudiante a buscar las notas");
                    idBuscar = Long.parseLong(br.readLine());
                    Estudiantes estudianteEncontrado = service.buscarPorId(idBuscar);

                    if (estudianteEncontrado != null) {
                        System.out.println("Estudinate Encotrado");
                        System.out.println("ID ESTUDIANTE " + estudianteEncontrado.getIdEstudiante());
                        System.out.println("Nombre del Estudiante " + estudianteEncontrado.getNombre());
                        System.out.println("Apellido del Estudiante: " + estudianteEncontrado.getApellido());
                        System.out.println("Email : " + estudianteEncontrado.getCorreo());
                        System.out.println("Direccion: " + estudianteEncontrado.getDirección());
                        System.out.println("Teléfono " + estudianteEncontrado.getTelefono());

                        Notas notas = service.obtenerNotas(idBuscar);
                        if (notas != null) {
                            System.out.println("Notas:");
                            System.out.println("Nota 1: " + notas.getNota1());
                            System.out.println("Nota 2: " + notas.getNota2());
                            System.out.println("Nota 3: " + notas.getNota3());
                            System.out.println("Examen: " + notas.getExamen());
                            System.out.println("Promedio: " + notas.getPromedio());
                            System.out.println("Estado: " + notas.getEstado());
                        } else {
                            System.out.println("Estudiante no encontrado");
                        }
                    } else {
                        System.out.println("Estudiante con ID " + idBuscar + " no encontrado");
                    }
                    break;

                case 5:
                    System.out.println("saliendo del systema");
                    break;
                default:
                    System.out.println("Opción no valida intente de Nuevo");
            }

        } while (opcion != 5);
    }
}
