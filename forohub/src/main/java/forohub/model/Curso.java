package forohub.model;

public enum Curso {
    CSHARP("C#"),
    VISUAL_BASIC("Visual Basic"),
    SQL_SERVER("SQL Server"),
    PYTHON("Python"),
    FOXPRO("FoxPro");

    private final String nombre;

    Curso(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    // Método opcional para buscar por nombre
    public static Curso fromNombre(String nombre) {
        for (Curso curso : values()) {
            if (curso.nombre.equalsIgnoreCase(nombre)) {
                return curso;
            }
        }
        throw new IllegalArgumentException("Curso no encontrado: " + nombre);
    }
}
