package tn.enis.test;

import tn.enis.observer.CurrentConditionsDisplay;
import tn.enis.observer.ForecastDisplay;
import tn.enis.observer.StatisticsDisplay;
import tn.enis.subject.WeatherData;

public class Test {
    public static void main(String[] args) {
        WeatherData wd = new WeatherData();

        StatisticsDisplay sd = new StatisticsDisplay();
        CurrentConditionsDisplay ccd = new CurrentConditionsDisplay();
        ForecastDisplay fd = new ForecastDisplay();

        wd.registerObserver(ccd);
        wd.registerObserver(fd);
        wd.registerObserver(sd);

        // 🔹 Premier relevé : journée chaude et humide
        wd.measurementChanged(30, 1012, 80);
        System.out.println("******");

        // 🔹 Deuxième relevé : baisse de température et pression
        wd.measurementChanged(24, 1008, 70);
        System.out.println("******");

        // 🔹 Troisième relevé : amélioration du temps
        wd.measurementChanged(27, 1016, 60);
        System.out.println("******");

        // 🔹 Quatrième relevé : pic de chaleur
        wd.measurementChanged(35, 1005, 50);
    }
}
