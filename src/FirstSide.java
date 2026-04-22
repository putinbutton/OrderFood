public class FirstSide {
    private String type;
    private String size;


    public FirstSide(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        size = size.toUpperCase();
        if (size.equals("S") || size.equals("M") || size.equals("L") || size.equals("BRAK")) {
            this.size = size;
        } else {
                throw new IllegalArgumentException("Nieprawidłowy rozmiar");

        }
    }

}
