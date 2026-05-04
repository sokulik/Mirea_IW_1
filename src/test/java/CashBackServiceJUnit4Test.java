import org.example.CashBackCounting;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CashBackServiceJUnit4Test {

    private final CashBackCounting service = new CashBackCounting();

    @Test
    public void shouldReturn100WhenAmountIs900() {
        assertEquals(100, service.remain(900));
    }

    @Test
    public void shouldReturn0WhenAmountIs1000() {
        assertEquals(0, service.remain(1000)); // Этот тест должен упасть
    }

    @Test
    public void shouldReturn500WhenAmountIs1500() {
        assertEquals(500, service.remain(1500));
    }
}