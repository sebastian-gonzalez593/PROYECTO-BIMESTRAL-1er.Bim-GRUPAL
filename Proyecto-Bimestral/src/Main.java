import controller.AlbumController;
import model.Album;
import model.Cromo;
import view.ConsolaVista;

public class Main {
    public static void main(String[] args) {
        Album album = crearAlbumMundial();
        ConsolaVista vista = new ConsolaVista();
        AlbumController controller = new AlbumController(album, vista);
        controller.iniciar();
    }

    private static Album crearAlbumMundial() {
        Album album = new Album();

        // Equipos con códigos FIFA y sin guion en los IDs
        agregarSeleccion(album, "Ecuador",      "América", 20);   // ECU1...ECU20
        agregarSeleccion(album, "Países Bajos", "Europa",   5);   // NED1...NED5
        agregarSeleccion(album, "Argentina",    "América",  5);   // ARG1...ARG5
        agregarSeleccion(album, "Brasil",       "América",  5);   // BRA1...BRA5
        agregarSeleccion(album, "Francia",      "Europa",   5);   // FRA1...FRA5
        agregarSeleccion(album, "Alemania",     "Europa",   5);   // ALE1...ALE5
        agregarSeleccion(album, "Japón",        "Asia",     5);   // JAP1...JAP5

        // Secciones especiales (con guion)
        album.agregarAlCatalogo(new Cromo("EST-1", "Estadio Lusail", "Especiales", true));
        album.agregarAlCatalogo(new Cromo("EST-2", "Estadio 974",   "Especiales", true));
        album.agregarAlCatalogo(new Cromo("LEY-1", "Pelé",           "Especiales", true));
        album.agregarAlCatalogo(new Cromo("TRO-1", "Trofeo Mundial", "Especiales", true));

        return album;
    }

    private static void agregarSeleccion(Album album, String nombrePais, String continente, int cantidadJugadores) {
        String prefijo;
        if (nombrePais.equals("Ecuador")) {
            prefijo = "ECU";
        } else if (nombrePais.equals("Países Bajos")) {
            prefijo = "NED";
        } else if (nombrePais.equals("Argentina")) {
            prefijo = "ARG";
        } else if (nombrePais.equals("Brasil")) {
            prefijo = "BRA";
        } else if (nombrePais.equals("Francia")) {
            prefijo = "FRA";
        } else if (nombrePais.equals("Alemania")) {
            prefijo = "ALE";
        } else if (nombrePais.equals("Japón")) {
            prefijo = "JAP";
        } else {
            prefijo = nombrePais.substring(0, 3).toUpperCase();
        }

        for (int i = 1; i <= cantidadJugadores; i++) {
            String id = prefijo + i;
            String nombreJugador = "Jugador " + i;
            album.agregarAlCatalogo(new Cromo(id, nombreJugador, nombrePais, false));
        }
    }
}