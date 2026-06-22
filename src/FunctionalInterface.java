import java.util.List;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalInterface {
	public static void main(String[] args) {
		// all these functional interface need to use
		
		List<Integer> intList =   List.of(1,2,3,4,5);
		Predicate<Integer> isEven = number -> number % 2 == 0;
		isEven.test(20);
		
		Supplier<Integer> randomNumberSupplier = () -> new Random().nextInt(100);
		randomNumberSupplier.get();
		
		Consumer<String> printMessage = message -> System.out.println("Message: " + message);

        printMessage.accept("Hello, World!"); // Output: Message: Hello, World!
        printMessage.accept("Java Functional Interfaces"); // Output: Message: Java Functional Interfaces
   
        Function<String, String> toUpperCase = input -> input.toUpperCase();

        System.out.println(toUpperCase.apply("hello")); // Output: HELLO
        System.out.println(toUpperCase.apply("world")); // Output: WORLD
		
		
		
	}

}
