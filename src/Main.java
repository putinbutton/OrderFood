import java.util.Scanner;

public class Main {
    public static void main(String [] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Witamy w sieci McZadro.");
        System.out.println("Dostępne burgery: Classic, Drwala, Meksykański, Chorizard, Biały-Wilk");
        System.out.println("Dostępne dodatki: pomidor, ser, cebula, bekon, naczosy, jalapeno");

        for(Toppings dodatki : Toppings.values()) {
            System.out.println(dodatki.name() + " : " + dodatki.getPrice() + " zł");
        }

        System.out.println("Podaj nazwę burgera: ");
        String burgerName = scanner.nextLine().trim();

        System.out.println("Podaj dodatki oddzielone spacją: ");
        String toppings = scanner.nextLine().trim();

//        Burger burger = new Burger(scanner.next(), scanner.nextLine());
//        burger.getBurger();
//        burger.getToppings();
//        burger.getTotalPriceBurger();
//        System.out.println("Zamówiono " + burger.getBurger() + " z " + burger.getToppings() + ". Do zapłaty: " + burger.getTotalPriceBurger() + " zł");
        FirstSide frytki = new FirstSide("frytki");
        SecondSide napoj = new SecondSide("cola");

        System.out.println("Podaj rozmiar frytek (BRAK/S/M/L): " );
        frytki.setSize(scanner.nextLine().trim());
        System.out.println("Podaj rozmiar napoju (BRAK/S/M/L): " );
        napoj.setSize(scanner.nextLine().trim());

        Menu zestaw = new Menu(burgerName, toppings, frytki, napoj);



        System.out.println("Koszyk: Burger " + zestaw.getBurger()
                + ", z " + zestaw.getToppings()
                + ", frytki " + frytki.getSize()
                + ", oraz napoj " + napoj.getSize());
        System.out.println("Do zapłaty: " + zestaw.getTotalPrice() + " zł");
    }

}