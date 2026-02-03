package practicaQA2;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class TiendaDescuentosTest {
    TiendaDescuentos tienda = new TiendaDescuentos();

    @Test
    void testVentaNormal() {
        // 2 unidades a 10€ = 20€ (Sin descuento)
        assertEquals(20.0, tienda.calcularPrecioFinal(10.0, 2));
    }

    @Test
    void testDescuento10() {
        // 10 unidades a 10€ = 100€ -> con 10% dto = 90€
        assertEquals(90.0, tienda.calcularPrecioFinal(10.0, 10));
    }

    @Test
    void testDescuento25() {
        // 50 unidades a 10€ = 500€ -> con 25% dto = 375€
        assertEquals(375.0, tienda.calcularPrecioFinal(10.0, 50));
    }

}