package ProgrammingBasics;

public class IfElseDemo {

    public String getWeather(int temp) {
        if (temp > 35) return "Very Hot";
        else if (temp >= 25) return "Warm";
        else if (temp >= 15) return "Cool";
        else return "Cold";
    }

    public String getGrade(int score) {
        if (score >= 90) return "A";
        else if (score >= 50) return "B";
        else return "F";
    }
}
