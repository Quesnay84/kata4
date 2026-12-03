package software.ulpgc.katas.infrastructure.adapters;

import io.javalin.http.Context;
import software.ulpgc.katas.domain.InvalidRequestException;
import software.ulpgc.katas.ports.Input;

public class ContextInput  implements Input {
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
                if (value == null || value.isEmpty()) throw new
                        InvalidRequestException("Parameter " + name + " is blank");
                return value;
            }

            @Override
            public int asInteger() {
                try{
                    return Integer.parseInt(asString());
                } catch (NumberFormatException e) {
                    throw new  InvalidRequestException("Parameter " + name + " most be numeric");
                }
            }
        };
    }
}
