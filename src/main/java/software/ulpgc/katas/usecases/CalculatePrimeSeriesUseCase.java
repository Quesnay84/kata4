package software.ulpgc.katas.usecases;

import software.ulpgc.katas.architecture.UseCase;
import software.ulpgc.katas.domain.InvalidRequestException;
import software.ulpgc.katas.domain.Series;
import software.ulpgc.katas.ports.Input;
import software.ulpgc.katas.ports.Output;
import software.ulpgc.katas.ports.SeriesSerializer;

import java.util.stream.IntStream;


public class CalculatePrimeSeriesUseCase implements UseCase {
    private final SeriesSerializer series;

    public CalculatePrimeSeriesUseCase(SeriesSerializer series) {
        this.series = series;
    }

    @Override
    public Output execute(Input input) {
        Series serie = calculate(validated(input.get("n").asInteger()));
        return  () -> series.serialize(serie);
    }

    private Series calculate(int n) {
        return new Series(IntStream.iterate(2, i-> i+1)
                .filter(this::isPrime)
                .limit(n)
                .boxed()
                .toList()
        );
    }

    private boolean isPrime(int n) {
        return IntStream.rangeClosed(2, (int)Math.sqrt(n)).noneMatch(i -> n % i == 0);
    }

    private int validated(int n) {
        if (n < 0) throw new InvalidRequestException("n parameter must be between " + n + " and" + maximum());
        if(n > maximum()) throw new InvalidRequestException( n + " parameter must be less than " + maximum());
        return n;
    }

    private int maximum() {
        return 10000;
    }
}
