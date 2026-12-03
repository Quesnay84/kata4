package software.ulpgc.katas.architecture;

import software.ulpgc.katas.domain.Series;
import software.ulpgc.katas.ports.Input;
import software.ulpgc.katas.ports.Output;

public interface UseCase {
    Output execute(Input input);
}
