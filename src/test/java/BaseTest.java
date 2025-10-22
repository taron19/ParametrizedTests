import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;

import static com.codeborne.selenide.Selenide.open;

public class BaseTest {
    private static final String baseUrl = "https://football.kulichki.net/";

    @BeforeAll
    public static void init() {
        configurationData();
        openPage();

    }

    private static void openPage(){
        open(baseUrl);
    }
    private static void configurationData(){
        Configuration.pageLoadStrategy = "eager";
        Configuration.timeout = 10000;
    }
}
