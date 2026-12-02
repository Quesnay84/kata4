package software.ulpgc.katas.ports;

import software.ulpgc.katas.domain.Series;

public interface SeriesSerializer {
    String serialize(Series series);
}
