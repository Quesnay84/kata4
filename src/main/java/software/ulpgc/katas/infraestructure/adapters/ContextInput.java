package software.ulpgc.katas.infraestructure.adapters;

import com.sun.jdi.request.InvalidRequestStateException;
import io.javalin.http.Context;
import software.ulpgc.katas.ports.Input;



public class ContextInput implements Input {
    private final Context context;

    public ContextInput(Context context) {
        this.context = context;
    }

    @Override
    public Parameter get(String name) {
        return new Parameter() {
            @Override
            public String asString() {
                String value = context.queryParam(name);
                if (value == null || value.isBlank()) throw new InvalidRequestStateException("Parameter " + name + " is empty");
                return value;
            }

            @Override
            public int asInteger() {
                try {
                    return Integer.parseInt(asString());
                } catch (NumberFormatException e) {
                    throw new InvalidRequestStateException("Parameter " + name + " is invalid");
                }
            }
        };
    }
}
