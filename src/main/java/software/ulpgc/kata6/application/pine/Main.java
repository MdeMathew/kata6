package software.ulpgc.kata6.application.pine;

import software.ulpgc.kata6.application.Desktop;
import software.ulpgc.kata6.application.MovieDeserializer;
import software.ulpgc.kata6.application.RemoteStore;

import java.sql.SQLException;

public class Main {

    static void main() throws SQLException {
        Desktop.create(new RemoteStore(MovieDeserializer::fromTsv))
                .display()
                .setVisible(true);
    }

}
