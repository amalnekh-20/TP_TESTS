package ma.ensa.tp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {

    private final Calculator calculator = new Calculator();
    private static final double EPS = 1e-9;

    // Cas normaux

    @Test
    void additionDeuxEntiers() {
        assertEquals(8, calculator.add(5, 3));
    }

    @Test
    void soustractionResultatNegatif() {
        assertEquals(-2, calculator.subtract(3, 5));
    }

    @Test
    void multiplicationDeuxEntiers() {
        assertEquals(24, calculator.multiply(6, 4));
    }

    @Test
    void divisionResultatDecimal() {
        assertEquals(3.5, calculator.divide(7, 2), EPS);
    }

    @Test
    void calculTotalNormal() {
        assertEquals(360, calculator.calculateTotal(120, 3), EPS);
    }

    @Test
    void remiseDixPourCent() {
        assertEquals(450, calculator.applyDiscount(500, 100), EPS);
    }

    //  Cas limites et exceptions

    @Test
    void multiplicationParZero() {
        assertEquals(0, calculator.multiply(8, 0));
    }

    @Test
    void divisionDeZeroParNombre() {
        assertEquals(0, calculator.divide(0, 5), EPS);
    }

    @Test
    void divisionParZeroLeveException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(5, 0));
    }

    @Test
    void totalAvecPrixZero() {
        assertEquals(0, calculator.calculateTotal(0, 2), EPS);
    }

    @Test
    void totalPrixNegatifLeveException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateTotal(-10, 2));
    }

    @Test
    void totalQuantiteZeroLeveException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateTotal(10, 0));
    }

    @Test
    void remiseZeroPourCent() {
        assertEquals(500, calculator.applyDiscount(500, 0), EPS);
    }

    @Test
    void remiseCentPourCent() {
        assertEquals(0, calculator.applyDiscount(500, 100), EPS);
    }

    @Test
    void remiseMontantNegatifLeveException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(-100, 10));
    }

    @Test
    void remiseTauxNegatifLeveException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(100, -1));
    }

    @Test
    void remiseTauxSuperieurACentLeveException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(100, 101));
    }
}