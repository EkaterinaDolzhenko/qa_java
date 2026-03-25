import com.example.Feline;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FelineTest {

    @Test
    public void eatMeatFelineShowsFood() throws Exception {
        Feline feline = new Feline();

        assertEquals(List.of("Животные", "Птицы", "Рыба"), feline.eatMeat());
    }

    @Test
    public void getFamilyFelineShowsFeline() {
        Feline feline = new Feline();

        assertEquals("Кошачьи", feline.getFamily());
    }

    @Test
    public void getKittensFelineShowsOne() {
        Feline feline = new Feline();

        assertEquals(1, feline.getKittens());
    }

    @Test
    public void getKittensFelineNumberShowsNumber() {
        Feline feline = new Feline();

        assertEquals(8, feline.getKittens(8));
    }
}
