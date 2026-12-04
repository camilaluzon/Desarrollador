package interfaz;

import modelo.Desarrollador;
import modelo.Proyecto;

public class MainDesarrollador {
    public static void main(String[] args) {
        Desarrollador d1 = new Desarrollador("D01", "Ana", "Backend", 20);
        Desarrollador d2 = new Desarrollador("D02", "Luis", "Frontend", 15);
        Desarrollador d3 = new Desarrollador("D03", "Carlos", "QA", 25);

        Proyecto proyecto = new Proyecto("Sistema de ventas");
        System.out.println(proyecto.mostrarEquipo());

        proyecto.agregarDesarrollador(d1);
        proyecto.agregarDesarrollador(d2);
        proyecto.agregarDesarrollador(d3);
        System.out.println(proyecto.mostrarEquipo());

        Desarrollador encontrado = proyecto.buscarDesarrollador("D01");
        if (encontrado != null) {
            System.out.println(encontrado.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrado.");
        }

        Desarrollador noEncontrado = proyecto.buscarDesarrollador("D99");
        if (noEncontrado != null) {
            System.out.println(noEncontrado.mostrarInformacion());
        } else {
            System.out.println("\nNo encontrado.");
        }

        System.out.println("\nEliminado: " + proyecto.eliminarDesarrollador("D02"));
        System.out.println("Total horas: " + proyecto.calcularTotalHoras());

        Desarrollador mayor = proyecto.obtenerMayorCarga();
        if (mayor != null) {
            System.out.println(mayor.mostrarInformacion());
        }
    }
}
