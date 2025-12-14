package software.ulpgc.kata6.architecture.viewmodel;

import software.ulpgc.kata6.architecture.model.Movie;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Stream;

public class HistogramBuilder {

    private final Map<String, String> labels;
    private final Stream<Movie> movies;

    public static HistogramBuilder with(Stream<Movie> movies) {
        if (movies == null) throw new IllegalArgumentException("movies cannot be null");
        return new HistogramBuilder(movies);
    }

    public HistogramBuilder(Stream<Movie> movies) {
        this.labels = new HashMap<>();
        this.movies = movies
                .filter(m -> m.year() >= 1900)
                .filter(m -> m.year() <= 2025);
    }

    public HistogramBuilder title(String title) {
        labels.put("title", title);
        return this;
    }

    public HistogramBuilder x(String x) {
        labels.put("x", x);
        return this;
    }

    public HistogramBuilder y(String y) {
        labels.put("y", y);
        return this;
    }

    public HistogramBuilder legend(String legend) {
        labels.put("legend", legend);
        return this;
    }

    public Histogram use(Function<Movie, Integer> binarize) {
        Histogram histogram = new Histogram(labels);
        movies.map(binarize).forEach(histogram::add);
        return histogram;
    }

}
