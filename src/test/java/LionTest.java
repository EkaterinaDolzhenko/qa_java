import com.example.Feline;
import com.example.Lion;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class LionTest {
    @Mock
    Feline mockFeline;

    @Test
    public void createLionWithAnotherSexException() {
        Exception exception = assertThrows(
                Exception.class,
                () -> new Lion("Другое", mockFeline)
        );

        assertEquals("Используйте допустимые значения пола животного - самец или самка", exception.getMessage());
    }
}