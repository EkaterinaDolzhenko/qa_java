import com.example.Feline;
import com.example.Lion;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;


@ExtendWith(MockitoExtension.class)
public class LionParameterizedTest {
    private static Stream<Object[]> dataManeTest() {
        return Stream.of(
                new Object[]{"Самец", true},   // пол и ожидаемое наличие гривы
                new Object[]{"Самка", false}
        );
    }

    @Mock
    Feline mockFeline;

    @ParameterizedTest
    @ValueSource(strings = {"Самец", "Самка"})
    public void getFoodLionWithDifferentSexShowsAnimals(String sex) throws Exception {
        Mockito.when(mockFeline.getFood("Хищник")).thenReturn(List.of("Животные"));

        Lion lion = new Lion(sex, mockFeline);

        assertEquals(List.of("Животные"), lion.getFood());
    }

    @ParameterizedTest
    @ValueSource(strings = {"Самец", "Самка"})
    public void getKittensLionWithDifferentSexShowsNumber(String sex) throws Exception {
        Mockito.when(mockFeline.getKittens()).thenReturn(5);

        Lion lion = new Lion(sex, mockFeline);

        assertEquals(5,lion.getKittens());
    }

    @ParameterizedTest
    @MethodSource("dataManeTest")
    public void doesHaveManeLionWithDifferentSex(String sex, boolean expectedMane) throws Exception {
        Lion lion = new Lion(sex, mockFeline);

        assertEquals(expectedMane, lion.doesHaveMane());
    }
}
