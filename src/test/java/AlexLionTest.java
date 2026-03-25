import com.example.AlexLion;
import com.example.Feline;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class AlexLionTest {
    @Mock
    Feline mockFeline;

    @Test
    void getKittensAlexLionShowsZero() throws Exception {
        AlexLion alexLionlion = new AlexLion(mockFeline);

        assertEquals(0, alexLionlion.getKittens());
    }

    @Test
    void getFriendsAlexLionShowsAllFriends() throws Exception {
        AlexLion alexLionlion = new AlexLion(mockFeline);

        assertEquals(List.of("Марти", "Глория", "Мелман"), alexLionlion.getFriends());
    }

    @Test
    void getPlaceOfLivingAlexLionShowsNewYorkZoo() throws Exception {
        AlexLion alexLionlion = new AlexLion(mockFeline);

        assertEquals("Нью-Йоркский зоопарк", alexLionlion.getPlaceOfLiving());
    }
}