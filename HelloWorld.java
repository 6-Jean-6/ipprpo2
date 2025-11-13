import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

public class HelloWorld {
    public static void main(String[] args) {
        String text = "Hello World!, Hello Vitaly!";
        
        try (OutputStreamWriter writer = new OutputStreamWriter(System.out, StandardCharsets.UTF_8)) {
            writer.write(text);
            writer.flush(); // Make sure everything is written
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
System.out.println("Quick change in master");
}