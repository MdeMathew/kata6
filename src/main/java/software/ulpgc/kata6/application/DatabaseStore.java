package software.ulpgc.kata6.application;

import software.ulpgc.kata6.architecture.io.Store;
import software.ulpgc.kata6.architecture.model.Movie;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Objects;
import java.util.stream.Stream;

public class DatabaseStore implements Store {

    private final Connection connection;

    public DatabaseStore(Connection connection) throws SQLException {
        this.connection = connection;
    }

    @Override
    public Stream<Movie> movies() throws SQLException {
        return moviesIn(query());
    }

    private Stream<Movie> moviesIn(ResultSet query) {
        return Stream.generate(() -> {
            try {
                return movieIn(query);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }).takeWhile(Objects::nonNull);
    }

    private Movie movieIn(ResultSet rs) throws SQLException {
        return rs.next() ? readFrom(rs) : null;
    }

    private Movie readFrom(ResultSet rs) throws SQLException {
        return new Movie(
                rs.getString(1),
                rs.getInt(2),
                rs.getInt(3)
        );
    }

    private ResultSet query() throws SQLException {
        return connection.createStatement().executeQuery("SELECT * FROM movies");
    }
}
