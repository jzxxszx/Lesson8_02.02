package Task1;

import java.util.ArrayList;

public class Forest {
    private ArrayList<MountainHare> hares;

    // объявите недостающие переменные и добавьте конструктор

    // добавьте метод setSeason(String newSeason)
    // в этом методе реализуйте логику смены цвета шубок зайцев-беляков

        // добавьте метод printHares()

    public Forest(ArrayList<MountainHare> hares) {
        this.hares = hares;
    }

    public static void setSeason(String season) {
        if (season.equals("зима")) {
            MountainHare.color = "Белый";
        } else {
            MountainHare.color = "Серо-рыжий";
        }
    }

    public void printHares() {
        for (MountainHare hare : hares) {
            System.out.println(hare);
        }
    }
}