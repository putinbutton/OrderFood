public class Burger {
    private String burger;
    private String toppings;
    private Pricing price = new Pricing();

    public Burger(String burger, String toppings) {
        this.burger = burger;
        this.toppings = toppings;
    }

    public String getBurger() {
        return burger;
    }

    public String getToppings() {
        return toppings;
    }

    public double getTotalPriceBurger() {
        double total = price.getBurger();

        if (toppings != null && !toppings.isBlank()) {
            String[] toppingList = toppings.trim().split("\\s+");
            int count = toppingList.length;
            total += count * price.getTopping();
        }


        return total;
    }
}