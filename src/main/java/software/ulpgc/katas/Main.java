package software.ulpgc.katas;

import com.google.gson.Gson;
import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;
import software.ulpgc.katas.domain.InvalidRequestException;
import software.ulpgc.katas.infraestructure.adapters.ContextInput;
import software.ulpgc.katas.infraestructure.adapters.GsonSeriesSerializer;
import software.ulpgc.katas.ports.Output;
import software.ulpgc.katas.usecases.CalculatePrimeSeriesUseCase;

import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Javalin.create(Main::init).start(8080);
    }

    private static void init(JavalinConfig config) {
        config.routes.get("/primes", Main::primes);
        config.routes.exception(InvalidRequestException.class, (e, context) -> badRequest(context, e));
    }


    private static void primes(Context context) {
        Output output = new CalculatePrimeSeriesUseCase(new GsonSeriesSerializer()).initiate(new ContextInput(context));
        context.status(200).contentType("application/json").result(output.result());
    }

    private static void badRequest(Context context, InvalidRequestException e) {
        context.status(400).contentType("application/json").result(new Gson().toJson(Map.of("error", e.getMessage())));
    }
}