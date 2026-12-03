package software.ulpgc.katas.ports;


public interface Input {
    Parameter get(String name);

    interface Parameter {
        String asString();
        int asInteger();
    }
}
