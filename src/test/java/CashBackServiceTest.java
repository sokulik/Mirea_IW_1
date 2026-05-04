import org.example.CashBackCounting;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CashBackServiceTest {

    private final CashBackCounting service = new CashBackCounting();

    @Test
    void shouldReturn100WhenAmountIs900() {
        assertEquals(100, service.remain(900));
    }

    @Test
    void shouldReturn0WhenAmountIs1000() {
        assertEquals(0, service.remain(1000));   // Этот тест упадёт — это и есть баг
    }

    @Test
    void shouldReturn500WhenAmountIs1500() {
        assertEquals(500, service.remain(1500));
    }
}