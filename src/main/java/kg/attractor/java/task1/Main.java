package kg.attractor.java.task1;

public class Main {

    public static void main(String[] args) {

        var cats = Cat.makeCats(10);

        System.out.println("Исходный список:");
        Printer.print(cats);

        System.out.println("Сортировка по породе:");
        cats.sort(Cat.compareByBreed);
        Printer.print(cats);

        System.out.println("Сортировка по имени и возрасту:");
        cats.sort(Cat.compareByNameAndAge);
        Printer.print(cats);

        System.out.println("Удаление котов цвета GINGER:");
        cats.removeIf(cat -> cat.getColor() == Cat.Color.GINGER);
        Printer.print(cats);

        System.out.println("Удаление котов с именем длиной 5 символов:");
        cats.removeIf(cat -> cat.getName().length() == 5);
        Printer.print(cats);
    }
}
