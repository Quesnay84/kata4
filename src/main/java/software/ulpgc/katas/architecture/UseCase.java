package software.ulpgc.katas.architecture;

import software.ulpgc.katas.ports.Input;
import software.ulpgc.katas.ports.Output;

public interface UseCase {
    Output initiate(Input input);
}
