package software.ulpgc.katas.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.katas.domain.InvalidRequestException;
import software.ulpgc.katas.ports.Input;
import software.ulpgc.katas.ports.SeriesSerializer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatePrimeSeriesUseCaseTest {
    @Test
    public void five_gives_the_first_five_primes() {
        assertEquals("[2, 3, 5, 7, 11]", primes(5));
    }

    @Test
    public void one_gives_only_two() {
        assertEquals("[2]", primes(1));
    }

    @Test
    public void zero_gives_an_empty_series() {
        assertEquals("[]", primes(0));
    }

    @Test
    public void maximum_is_accepted() {
        assertEquals(10000, primes(10000).split(",").length);
    }

    @Test
    public void negative_is_rejected() {
        assertThrows(InvalidRequestException.class, () -> primes(-1));
    }

    @Test
    public void above_maximum_is_rejected() {
        assertThrows(InvalidRequestException.class, () -> primes(10001));
    }

    private String primes(int n) {
        return new CalculatePrimeSeriesUseCase(plainSerializer()).initiate(inputOf(n)).result();
    }

    private SeriesSerializer plainSerializer() {
        return series -> series.values().toString();
    }

    private Input inputOf(int n) {
        return name -> new Input.Parameter() {
            @Override
            public int asInteger() {
                return n;
            }

            @Override
            public String asString() {
                return String.valueOf(n);
            }
        };
    }
}