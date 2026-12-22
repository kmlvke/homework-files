package kg.attractor.java.task1;

public class Main {

    public static void main(String[] args) {

        var cats = Cat.makeCats(10);

        System.out.println("Исходный список:");
        Printer.print(cats);

        System.out.println("Сортировка по породе:");
        cats.sort(Cat.compareByBreed);
        Printer.print(cats);

        System.out.println("Сортировка по имени:");
        cats.sort(Cat.compareByName);
        Printer.print(cats);

        System.out.println("Сортировка по имени и возрасту:");
        cats.sort(Cat.compareByNameAndAge);
        Printer.print(cats);
    }
}