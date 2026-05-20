// Cambiar 'public abstract class Jugador' por:
public class Jugador extends Persona implements Calificable, Exportable {
    private String posicion;
    private int    dorsal;
    private int    goles;
    private int    asistencias;
    private int    minutosJugados;
    private String equipo;

    public Jugador(int id, String nombre, int edad, String nacionalidad, String posicion, int dorsal, String equipo) {
        super(id, nombre, edad, nacionalidad);

        if (dorsal < 1 || dorsal > 99)
            throw new IllegalArgumentException("Dorsal inválido: " + dorsal);

        this.posicion       = posicion;
        this.dorsal         = dorsal;
        this.goles          = 0;
        this.asistencias    = 0;
        this.minutosJugados = 0;
        this.equipo         = equipo;
    }

    public int getGoles() { return goles; }
    public void setGoles(int goles) {
        if (goles < 0) throw new IllegalArgumentException("Goles no puede ser negativo");
        this.goles = goles;
    }
    public int    getDorsal()         { return dorsal; }
    public int    getAsistencias()    { return asistencias; }
    public String getPosicion()       { return posicion; }
    public String getEquipo()         { return equipo; }
    public int    getMinutosJugados() { return minutosJugados; }

    public double calcularGolesP90() {
        if (minutosJugados == 0) return 0.0;
        return ((double) goles / minutosJugados) * 90;
    }

    public boolean esTitular() {
        return minutosJugados > 45;
    }

    @Override
    public double calcularCalificacion() {
        double calif = (goles * 3.0)
                + (asistencias * 1.5)
                + ((minutosJugados / 90.0) * 0.5);
        return Math.min(calif, 10.0);
    }

    @Override
    public String getNivelRendimiento() {
        double c = calcularCalificacion();
        return c >= 7.5 ? "🏆 CRACK" : c >= 5.0 ? "✅ REGULAR" : "⚠️ BAJO RENDIMIENTO";
    }

    @Override
    public String exportarDatos() {
        return "Jugador: " + getNombre() + " | Equipo: " + equipo
                + " | Goles: " + goles + " | Calif: "
                + String.format("%.2f", calcularCalificacion());
    }

    @Override
    public String exportarCSV() {
        return getId() + "," + getNombre() + ","
                + getNacionalidad() + "," + posicion + ","
                + dorsal + "," + goles + ","
                + asistencias + "," + equipo;
    }

    @Override
    public String describir() {
        return "JUGADOR: " + toString()
                + "\n   Posición: " + posicion
                + " | Dorsal: #" + dorsal
                + " | Equipo: " + equipo
                + "\n   Goles: " + goles
                + " | Asistencias: " + asistencias
                + " | Minutos: " + minutosJugados
                + "\n   Calificación: " + String.format("%.2f", calcularCalificacion())
                + " — " + getNivelRendimiento();
    }
}