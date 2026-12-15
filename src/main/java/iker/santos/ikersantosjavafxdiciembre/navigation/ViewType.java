package iker.santos.ikersantosjavafxdiciembre.navigation;

public enum ViewType {

    LOGIN("login-view.fxml", "Vista A - Login"),
    BIENVENIDA("bienvenida-view.fxml", "Vista B - Bienvenida");

    private static final String CARPETA_VISTAS = "/iker/santos/ikersantosjavafxdiciembre/views/";

    private final String archivoFXML;
    private final String titulo;

    ViewType(String archivoFXML, String titulo) {
        this.archivoFXML = archivoFXML;
        this.titulo = titulo;
    }

    public String getRutaFXML() {
        return CARPETA_VISTAS + archivoFXML;
    }

    public String getTitulo() {
        return titulo;
    }
}
