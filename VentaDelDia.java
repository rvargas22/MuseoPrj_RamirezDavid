import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa la venta de boletos en un día específico.
 * Relación: AGREGACIÓN con BoletoMuseo (TODO-PARTE) mediante la lista boletosVendidos.
 */
public class VentaDelDia {
    /** Fecha de la venta en formato yyyy-MM-dd. */
    private String fechaDeLaVenta;
    /** Colección de boletos vendidos (PARTEs del TODO). */
    private List<BoletoMuseo> boletosVendidos;

    /**
     * Crea la venta del día, inicializando fecha actual y la colección de boletos.
     */
    public VentaDelDia() {
        fechaDeLaVenta = establecerFechaDeLaVenta();
        boletosVendidos = new ArrayList<>();
    }

    /**
     * Registra un boleto vendido (agrega a la colección).
     * param boleto boleto vendido
     */
    public void registrarVentaBoleto(BoletoMuseo boleto) {
        boletosVendidos.add(boleto);
    }

    /**
     * Calcula el total de la venta del día sumando los precios de todos los boletos.
     * return total vendido
     */
    public double calcularTotalVentaDelDia() {
        double total = 0.0;
        for (BoletoMuseo b : boletosVendidos) {
            total += b.getPrecio();
        }
        return total;
    }

    /**
     * Fija la fecha de la venta con la fecha actual formateada.
     * @return texto con la fecha actual en formato yyyy-MM-dd
     */
    private String establecerFechaDeLaVenta() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.now().format(f);
    }

    /**
     * Devuelve un resumen legible de la venta del día.
     * return detalle de la venta
     */
    public String toString() {
        String msg = "VentaDelDia\n";
        msg += "  Fecha: " + fechaDeLaVenta + "\n";
        msg += "  Cantidad de boletos: " + boletosVendidos.size() + "\n";
        msg += "  Detalle:\n";
        for (BoletoMuseo b : boletosVendidos) {
            msg += "    - Boleto #" + b.getNumeroBoleto() + " | " + b.getPrecio() + "\n";
        }
        msg += "  Total: " + calcularTotalVentaDelDia();
        return msg;
    }
}