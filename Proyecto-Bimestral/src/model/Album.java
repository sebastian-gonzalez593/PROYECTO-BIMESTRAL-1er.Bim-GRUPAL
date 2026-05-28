package model;

import java.util.*;

public class Album {
    private Map<String, Cromo> catalogo;
    private Set<String> pegadas;
    private Map<String, Integer> repetidas;

    public Album() {
        catalogo = new LinkedHashMap<>();
        pegadas = new HashSet<>();
        repetidas = new HashMap<>();
    }

    public void agregarAlCatalogo(Cromo cromo) {
        catalogo.put(cromo.getId(), cromo);
    }

    // Método para registrar un cromo manualmente (opción 1)
    public void registrarCromo(String id) {
        if (catalogo.get(id) == null) {
            System.out.println("El cromo con ID " + id + " no existe en el álbum.");
            return;
        }
        if (pegadas.contains(id)) {
            System.out.println("Este cromo ya lo tienes.");
        } else {
            pegadas.add(id);
            System.out.println("Cromo " + id + " pegado con éxito.");
        }
    }

    // Método usado internamente por el simulador de sobres (sí genera repetidas)
    private void pegarCromoSobre(String id) {
        if (catalogo.get(id) == null) {
            return; // no debería pasar, pero por seguridad
        }
        if (pegadas.contains(id)) {
            Integer cantidadActual = repetidas.get(id);
            if (cantidadActual == null) {
                repetidas.put(id, 1);
            } else {
                repetidas.put(id, cantidadActual + 1);
            }
            System.out.println("(Repetido) " + id + " añadido a repetidas.");
        } else {
            pegadas.add(id);
            System.out.println("¡Nuevo! " + id + " pegado.");
        }
    }

    public void abrirSobre(int cantidad) {
        if (catalogo.isEmpty()) {
            System.out.println("El álbum no tiene cromos en el catálogo.");
            return;
        }
        List<String> ids = new ArrayList<>(catalogo.keySet());
        Random rand = new Random();
        System.out.println("Abriendo sobre con " + cantidad + " cromos...");
        for (int i = 0; i < cantidad; i++) {
            String idAleatorio = ids.get(rand.nextInt(ids.size()));
            pegarCromoSobre(idAleatorio);
        }
    }

    public boolean intercambiar(String idRepetido, String idFaltante) {
        if (catalogo.get(idRepetido) == null || catalogo.get(idFaltante) == null) {
            System.out.println("Algún ID no existe en el catálogo.");
            return false;
        }
        Integer cantidadRepetido = repetidas.get(idRepetido);
        if (cantidadRepetido == null || cantidadRepetido <= 0) {
            System.out.println("No tienes repetido el cromo " + idRepetido);
            return false;
        }
        if (pegadas.contains(idFaltante)) {
            System.out.println("El cromo " + idFaltante + " ya está pegado, no puedes intercambiarlo.");
            return false;
        }
        if (cantidadRepetido == 1) {
            repetidas.remove(idRepetido);
        } else {
            repetidas.put(idRepetido, cantidadRepetido - 1);
        }
        pegadas.add(idFaltante);
        System.out.println("Intercambio exitoso: entregas " + idRepetido + " y recibes " + idFaltante);
        return true;
    }

    public String generarEstadisticas() {
        int total = catalogo.size();
        int pegados = pegadas.size();
        double porcentaje = (total > 0) ? (pegados * 100.0 / total) : 0;

        String resultado = "";
        resultado += "=== ESTADÍSTICAS DEL ÁLBUM ===\n";
        resultado += "Llenado total: " + String.format("%.2f", porcentaje) + "% (" + pegados + "/" + total + ")\n";

        // Faltantes por selección
        Map<String, List<String>> faltantesPorSeleccion = new LinkedHashMap<>();
        for (Cromo c : catalogo.values()) {
            if (!pegadas.contains(c.getId())) {
                String detalle = c.getId() + " (" + c.getNombre() + ")";
                List<String> lista = faltantesPorSeleccion.get(c.getSeleccion());
                if (lista == null) {
                    lista = new ArrayList<>();
                    faltantesPorSeleccion.put(c.getSeleccion(), lista);
                }
                lista.add(detalle);
            }
        }

        resultado += "\nFaltantes por selección:\n";
        if (faltantesPorSeleccion.isEmpty()) {
            resultado += "  ¡Álbum completo!\n";
        } else {
            for (Map.Entry<String, List<String>> entry : faltantesPorSeleccion.entrySet()) {
                String seleccion = entry.getKey();
                List<String> lista = entry.getValue();
                resultado += "  " + seleccion + ": " + lista.size() + " faltantes\n";
                for (String detalle : lista) {
                    resultado += "    - " + detalle + "\n";
                }
            }
        }

        // Repetidos
        resultado += "\nCromos repetidos (disponibles para negociar):\n";
        if (repetidas.isEmpty()) {
            resultado += "  Ninguno\n";
        } else {
            for (Map.Entry<String, Integer> entry : repetidas.entrySet()) {
                String id = entry.getKey();
                Cromo c = catalogo.get(id);
                resultado += "  " + id + " (" + c.getNombre() + ") x" + entry.getValue() + "\n";
            }
        }
        return resultado;
    }

    public String mostrarAlbumCompleto() {
        String resultado = "=== ÁLBUM COMPLETO ===\n";
        for (Cromo c : catalogo.values()) {
            String estado = pegadas.contains(c.getId()) ? "[PEGADO]" : "[FALTANTE]";
            resultado += c.getId() + " " + c.getNombre() + " - " + estado + "\n";
        }
        return resultado;
    }

    // Getters
    public Map<String, Cromo> getCatalogo() { return catalogo; }
    public Set<String> getPegadas() { return pegadas; }
    public Map<String, Integer> getRepetidas() { return repetidas; }
}