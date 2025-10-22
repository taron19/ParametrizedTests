import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

import java.util.stream.Stream;


import static com.codeborne.selenide.Condition.textCaseSensitive;
import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.*;

public class DataProviderTesting extends BaseTest {


    //только 1 аргумент valueSource подставляется в параметр
    @DisplayName("проверка соответствия команд к лигам")
    @Tag("MAJOR")
    @ParameterizedTest(name = "проверка присуствия {0} в английской лиге")
    @ValueSource(strings = {
            "Бернли", "Ливерпуль", "Челси",
    })
    void checkTeamReference(String team) {
        $("a[href='/england/']").click();
        $("tbody").shouldHave(textCaseSensitive(team));

    }


    //несколько аргументов csvSource может быть в параметре метода
    @DisplayName("проверка соответствия команд к тренеру")
    @Tag("MAJOR")
    @ParameterizedTest()
    @CsvSource(value = {
            "Зенит, Сергей Семак",
            "ЦСКА, Фабио Челестини",
            "Рубин, Рашид Рахимов",
    })
    void checkTeamAndCoachReference(String team, String coach) {
        $("a[href='/ruschamp/']").click();
        $(byTextCaseInsensitive(team)).click();

        $(withText("Главный тренер")).shouldHave(textCaseSensitive(coach));

    }

    @DisplayName("проверка соответствия команд к тренеру")
    @ParameterizedTest()
    @CsvFileSource(resources = "/football.csv")
    void checkTeamAndCoachReferenceByCsvFile(String team, String coach) {
        $("a[href='/ruschamp/']").click();
        $(byTextCaseInsensitive(team)).click();

        $(withText("Главный тренер")).shouldHave(textCaseSensitive(coach));

    }

    public static Stream<Arguments> dataProvider(){

        return Stream.of(Arguments.of("Зенит","Сергей Семак"),
                Arguments.of("Рубин"," Рашид Рахимов"),
                Arguments.of( "ЦСКА"," Фабио Челестини"));
    }

    //сложный набор данных(List,Set etc)
    @ParameterizedTest
    @MethodSource("dataProvider")
    void checkTeamAndCoachReferenceMethodSource(String team, String coach){
        $("a[href='/ruschamp/']").click();
        $(byTextCaseInsensitive(team)).click();

        $(withText("Главный тренер")).shouldHave(textCaseSensitive(coach));

    }

}
