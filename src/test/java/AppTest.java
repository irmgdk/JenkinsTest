import org.junit.jupiter.api.Test;
import java.net.HttpURLConnection;
import java.net.URL;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {
    @Test
    public void testUrl() throws Exception {
        URL url = new URL("https://example.com");
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.connect();

        int code = connection.getResponseCode();
        System.out.println("Gelen Yanıt Kodu: " + code);

        // Site açılıyorsa 200 döner. Eğer 200 değilse test kalır.
        assertEquals(200, code, "Eyvah! Siteye ulaşılamıyor.");
    }
}