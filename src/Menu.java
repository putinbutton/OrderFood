public class Menu extends Burger{
    private Pricing price = new Pricing();
    private FirstSide firstSide;
    private SecondSide secondSide;



    public Menu(String burger, String toppings, FirstSide firstSide, SecondSide secondSide) {
        super(burger, toppings);
        this.firstSide = firstSide;
        this.secondSide = secondSide;
    }

    public Menu(String burger, String toppings) {
        super(burger, toppings);
    }

    public FirstSide getFirstSide() {
        return firstSide;
    }

    public SecondSide getSecondSide() {
        return secondSide;
    }

    public double getTotalPrice () {
        double total = getTotalPriceBurger();
        if(firstSide != null && firstSide.getSize() != null){
            total += getSidePrice(firstSide.getSize());
        }
        if(secondSide != null && secondSide.getSize() != null) {
            total += getSidePrice(secondSide.getSize());
        }
        return Math.round(total * 100.0) / 100.0;
    }
    public double getSidePrice(String size) {
        return switch (size.toUpperCase()) {
            case "S" -> price.getS();
            case "M" -> price.getM();
            case "L" -> price.getL();
            case "BRAK" -> price.getBez();
            default -> 0;
        };
    }
}
