package software.ulpgc.kata3.serializer;

import software.ulpgc.kata3.model.Movie;

public interface MovieParser {
    Movie from(String str);
}
