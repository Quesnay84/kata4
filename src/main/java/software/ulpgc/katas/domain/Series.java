package software.ulpgc.katas.domain;

import java.util.List;

public record Series(List<Integer> values) {
    public Series {
        values = List.copyOf(values);
    }
}
