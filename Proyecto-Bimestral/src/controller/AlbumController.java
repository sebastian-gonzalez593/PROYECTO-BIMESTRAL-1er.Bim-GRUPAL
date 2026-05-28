package controller;

import model.Album;
import view.ConsolaVista;

public class AlbumController {
    private Album album;
    private ConsolaVista vista;

    public AlbumController(Album album, ConsolaVista vista) {
        this.album = album;
        this.vista = vista;
    }

    public void iniciar() {
        boolean salir = false;
        while (!salir) {
            vista.mostrarMenu();
            int opcion = vista.leerOpcion();
            switch (opcion) {
                case 1: registrarCromoManual(); break;
                case 2: simularSobre(); break;
                case 3: mostrarEstadisticas(); break;
                case 4: intercambiarCromos(); break;
                case 5: mostrarAlbum(); break;
                case 6: salir = true; break;
                default: vista.mostrarMensaje("Opción inválida.");
            }
        }
        vista.mostrarMensaje("¡Hasta luego!");
    }

    private void registrarCromoManual() {
        String id = vista.leerTexto("ID del cromo a registrar: ");
        album.registrarCromo(id);
    }

    private void simularSobre() {
        int cantidad = vista.leerEntero("Cantidad de cromos por sobre: ");
        if (cantidad <= 0) {
            vista.mostrarMensaje("Cantidad no válida.");
            return;
        }
        album.abrirSobre(cantidad);
    }

    private void mostrarEstadisticas() {
        vista.mostrarMensaje(album.generarEstadisticas());
    }

    private void intercambiarCromos() {
        String idRepetido = vista.leerTexto("ID del cromo repetido que entregas: ");
        String idFaltante = vista.leerTexto("ID del cromo faltante que deseas: ");
        album.intercambiar(idRepetido, idFaltante);
    }

    private void mostrarAlbum() {
        vista.mostrarMensaje(album.mostrarAlbumCompleto());
    }
}