import java.util.Optional;

public class OptionalDemo {
    public static void main(String[] args) {

        Optional<String> name = Optional.of("Nikhita");
        Optional<String> value = Optional.ofNullable(null);
        Optional<String> empty = Optional.empty();

        System.out.println(name);
        System.out.println(value);
        System.out.println(empty);

        System.out.println(name.isPresent());
        System.out.println(value.isPresent());

        System.out.println(name.get());
        System.out.println(value.orElse("Default Name"));
    }
}