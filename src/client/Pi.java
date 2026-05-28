package client;

import compute.Task;
import java.math.BigDecimal;

public class Pi implements Task<BigDecimal> {

    private static final long serialVersionUID = 227L;
    private static final BigDecimal FOUR = BigDecimal.valueOf(4);
    private static final int roundingMode = BigDecimal.ROUND_HALF_EVEN;

    private final int digits;

    public Pi(int digits) {
        this.digits = digits;
    }

    @Override
    public BigDecimal execute() {
        return computePi(digits);
    }

    public static BigDecimal computePi(int digits) {
        int scale = digits + 5; // Запас точності для проміжних обчислень

        //Формула Мейчіна: pi = 4 * (4 * arctan(1/5) - arctan(1/239))
        BigDecimal arctan1_5 = arctan(5, scale);
        BigDecimal arctan1_239 = arctan(239, scale);

        BigDecimal pi = FOUR.multiply(FOUR.multiply(arctan1_5).subtract(arctan1_239));
        return pi.setScale(digits, roundingMode);
    }

    //озкладання arctan(1/d) у степеневий ряд Тейлора
    public static BigDecimal arctan(int inverseX, int scale) {
        BigDecimal result, numer, term;
        BigDecimal invX = BigDecimal.valueOf(inverseX);
        BigDecimal invX2 = BigDecimal.valueOf((long) inverseX * inverseX);

        numer = BigDecimal.ONE.divide(invX, scale, roundingMode);
        result = numer;

        int i = 1;
        do {
            numer = numer.divide(invX2, scale, roundingMode);
            int denom = 2 * i + 1;
            term = numer.divide(BigDecimal.valueOf(denom), scale, roundingMode);
            if (i % 2 != 0) {
                result = result.subtract(term);
            } else {
                result = result.add(term);
            }
            i++;
        } while (term.compareTo(BigDecimal.ZERO) != 0);

        return result;
    }
}