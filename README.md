# OrderFood

OrderFood to prosta aplikacja konsolowa napisana w Javie, która symuluje składanie zamówienia w restauracji typu fast food. Użytkownik wybiera burgera, dodatki oraz rozmiar frytek i napoju, a program oblicza końcową cenę zamówienia.

## Funkcje

- wybór burgera
- dodawanie toppingów
- wybór rozmiaru frytek
- wybór rozmiaru napoju
- obliczanie całkowitej ceny zamówienia
- podstawowa walidacja danych wejściowych

## Technologie

- Java
- Programowanie obiektowe (OOP)
- Enum
- Scanner do obsługi wejścia użytkownika

## Struktura projektu

- `Main.java` - uruchamianie programu i kontakt z użytkownikiem
- `Burger.java` - model burgera i obliczanie ceny burgera
- `Menu.java` - zestaw zawierający burgera, frytki i napój
- `FirstSide.java` - obsługa pierwszego dodatku, np. frytek
- `SecondSide.java` - obsługa drugiego dodatku, np. napoju
- `Pricing.java` - przechowywanie cen
- `Toppings.java` - lista dostępnych dodatków w formie enum

## Jak uruchomić

1. Otwórz projekt w IntelliJ IDEA lub innym IDE obsługującym Javę.
2. Przejdź do folderu `src`.
3. Skompiluj pliki:
   ```bash
   javac *.java