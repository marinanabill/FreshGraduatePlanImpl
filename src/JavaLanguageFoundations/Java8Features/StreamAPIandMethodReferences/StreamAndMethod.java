package JavaLanguageFoundations.Java8Features.StreamAPIandMethodReferences;
import java.util.List;

public class StreamAndMethod {
List<String> names = List.of("Alice", "Bob", "Charlie", "Anna");

public void demonstrateStream() {
    names.stream()                     // source
         .filter(n -> n.startsWith("A"))  // intermediate
         .map(String::toUpperCase)         // method reference
         .forEach(System.out::println);    // method reference
}
// Output:
// ALICE
// ANNA
}
