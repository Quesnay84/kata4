package software.ulpgc.katas.usecases;

import software.ulpgc.katas.architecture.*;
import software.ulpgc.katas.domain.*;
import software.ulpgc.katas.ports.*;
import java.util.stream.IntStream;

public class CalculatePrimeSeriesUseCase implements UseCase {
    private final SeriesSerializer serializer;

    public CalculatePrimeSeriesUseCase(SeriesSerializer serializer) {
        this.serializer = serializer;
    }

    @Override
    public Output initiate(Input input) {
        Series serie = calculate(validated(input.get("n").asInteger()));
        return () -> serializer.serialize(serie);
    }

    private Series calculate(int n) {
        return new Series(IntStream.iterate(2, i -> i + 1)
                .filter(this::isPrime)
                .limit(n)
                .boxed()
                .toList()
        );
    }

    private boolean isPrime(int n) {
        return IntStream.rangeClosed(2, (int) Math.sqrt(n)).noneMatch(divisor -> n % divisor == 0);
    }

    private int validated(int n) {
        if (n < 0) throw new InvalidRequestException("Parameter n is negative, must be positive and lower than: " + maximum());
        if (n > maximum()) throw new InvalidRequestException("Parameter n is higher than: " + maximum());
        return n;
    }

    private int maximum() { return 10000; }
}
