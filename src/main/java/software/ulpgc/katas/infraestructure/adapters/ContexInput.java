package software.ulpgc.katas.infraestructure.adapters;

import software.ulpgc.katas.ports.Input;

import javax.naming.Context;

public class ContexInput implements Input {
    private final Context context;

    public ContexInput(Context context) {
        this.context = context;
    }

    @Override
    public Parameter get(String name) {
        return new Parameter() {
            @Override
            public String asString() {
                String value = context
            }

            @Override
            public int asInteger() {
                return 0;
            }
        }
    }
}
