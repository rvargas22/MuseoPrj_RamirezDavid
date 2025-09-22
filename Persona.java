/**
 * Representa a una persona que puede tener asignado un boleto del museo.
 * Relación: asociación con BoletoMuseo (rol miBoleto, cardinalidad 1).
 */
public class Persona {
    /** Nombre de la persona. */
    private String nombre;
    /** Identificación de la persona. */
    private String identificacion;
    /** Referencia al boleto asignado (asociación 1:1). */
    private BoletoMuseo miBoleto;

    /**
     * Crea una persona con nombre e identificación.
     * parametro nombre es el atributo nombre
     * parametro de ident es el atributo identificación
     */
    public Persona(String nombre, String ident) {
        this(nombre);
        identificacion = ident;
    }

    /**
     * Crea una persona con nombre.
     * parametro nombre es el atributo nombre
     */
    public Persona(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Establece/actualiza la identificación.
     * @param pIdentificacion nueva identificación
     */
    public void setIdentificacion(String pIdentificacion) {
        identificacion = pIdentificacion;
    }

    /**
     * Asigna un boleto a la persona (cardinalidad 1).
     * parametro pMiBoleto boleto a asignar
     */
    public void asignarBoleto(BoletoMuseo pMiBoleto) {
        miBoleto = pMiBoleto;
    }

    /**
     * Consulta el número del boleto asignado.
     * return número de boleto
     * indica NullPointerException si no hay boleto asignado
     */
    public int consultarMiNumeroDeBoleto() {
        return miBoleto.getNumeroBoleto();
    }

    /**
     * Devuelve una representación en texto de la persona y su boleto (si aplica).
     * return detalle de la persona
     */
    public String toString() {
        String msg = "Persona\n";
        msg += "  Nombre: " + nombre + "\n";
        msg += "  Identificacion: " + identificacion + "\n";
        if (miBoleto != null) {
            msg += "  Boleto asignado: #" + miBoleto.getNumeroBoleto() + "\n";
        } else {
            msg += "  Boleto asignado: (ninguno)\n";
        }
        return msg;
    }
}