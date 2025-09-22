import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Representa un boleto vendido por el museo.
 * Incorpora un contador global para numeración consecutiva y la fecha de emisión.
 * Relación: es PARTE en la agregación con VentaDelDia; asociación con Persona.
 */
public class BoletoMuseo {
    /** Precio del boleto en moneda local. */
    private double precio;
    /** Número único del boleto (consecutivo global). */
    private int numeroBoleto;
    /** Fecha de emisión del boleto en formato yyyy-MM-dd. */
    private String fechaEmision;
    /** Contador global de boletos creados (atributo de clase). */
    private static int contador = 0;

    /**
     * Crea un boleto con el precio indicado, asignando número consecutivo y fecha de emisión.
     * param precio es el atributo del precio del boleto
     */
    public BoletoMuseo(double precio) {
        this.precio = precio;
        contador++;
        this.numeroBoleto = contador;
        this.fechaEmision = establecerFechaEmisionBoleto();
    }

    /**
     * Establece la fecha de emisión con la fecha actual formateada.
     * return retorna texto con la fecha actual en formato yyyy-MM-dd
     */
    private String establecerFechaEmisionBoleto() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.now().format(f);
    }

    /**
     * Consulta el total acumulado de boletos creados.
     * return indica la cantidad de boletos creados en la ejecución
     */
    public static int getContador() {
        return contador;
    }

    /**
     * Consulta el número único del boleto.
     * return da el número de boleto
     */
    public int getNumeroBoleto() {
        return numeroBoleto;
    }

    /**
     * Consulta el precio del boleto.
     * return da el precio
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Devuelve una representación en texto del boleto.
     * return detalle del boleto (número, precio, fecha)
     */
    public String toString() {
        String msg = "BoletoMuseo\n";
        msg += "  Numero: " + numeroBoleto + "\n";
        msg += "  Precio: " + precio + "\n";
        msg += "  Fecha Emision: " + fechaEmision;
        return msg;
    }
}