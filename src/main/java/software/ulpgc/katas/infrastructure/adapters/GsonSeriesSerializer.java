package software.ulpgc.katas.infrastructure.adapters;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import software.ulpgc.katas.domain.Series;
import software.ulpgc.katas.ports.Output;
import software.ulpgc.katas.ports.SeriesSerializer;

public class GsonSeriesSerializer implements SeriesSerializer {
    @Override
    public String serialize(Series series) {
        return new GsonBuilder().create().toJson(series.values());
    }
}
