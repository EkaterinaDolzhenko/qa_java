import com.example.Cat;
import com.example.Feline;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class CatTest {
    @Mock
    Feline mockFeline;

    @Test
    public void getSoundCatMeow(){
        Cat cat = new Cat(mockFeline);
        assertEquals("Мяу", cat.getSound());
    }

    @Test
    public void getFoodCatMeat() throws Exception {
        Mockito.when(mockFeline.eatMeat()).thenReturn(List.of("Мясо"));

        Cat cat = new Cat(mockFeline);
        assertEquals(List.of("Мясо"), cat.getFood());

        // Проверяем, что метод вызван
        Mockito.verify(mockFeline, Mockito.times(1)).eatMeat();
    }
}
