package software.ulpgc.katas.usecases;

import com.sun.jdi.request.InvalidRequestStateException;
import software.ulpgc.katas.architecture.UseCase;
import software.ulpgc.katas.domain.Series;
import software.ulpgc.katas.ports.Input;
import software.ulpgc.katas.ports.Output;
import software.ulpgc.katas.ports.SeriesSerializer;

import java.util.stream.IntStream;

public class CalculatePrimeSeriesUseCase implements UseCase {
    private final SeriesSerializer serial;

    public CalculatePrimeSeriesUseCase(SeriesSerializer serial) {
        this.serial = serial;
    }

    @Override
    public Output execute(Input input) {
        Series series = calculate(validated(input.get("n").asInteger()));
        return () -> serial.serialize(series);
    }

    private Series calculate(int n) {
        return new Series(IntStream.iterate(2, i -> i + 1)
                .filter(this::isPrim)
                .limit(n)
                .boxed()
                .toList()
        );
    }

    private boolean isPrim(int n) {
        return IntStream.rangeClosed(2, (int) Math.sqrt(n)).noneMatch(d -> n % d == 0);
    }

    private int validated(int n) {
        if(n < 0 || n > maximum()) throw new InvalidRequestStateException("Parameter n must be between 0 and 10000");
        return n;
    }

    private int maximum() {
        return 10000;
    }
}
