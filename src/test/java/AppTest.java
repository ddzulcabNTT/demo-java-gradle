import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {

    @Test
    void debeSaludarCorrectamente() {
        assertEquals(
            "Hola desde Java y Gradle",
            App.saludar()
        );
    }
}