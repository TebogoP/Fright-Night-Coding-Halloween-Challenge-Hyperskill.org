import java.util.Arrays;
import java.util.stream.Stream;

public class GenerateStream {
    public static Stream<String> getStreamFrom(String[] args) {
        return Arrays.stream(args);
    }
}
