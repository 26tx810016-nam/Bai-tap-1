public class Book {
    private String title;
    private String author;
    private double price;
    private boolean inStock;

    public Book(String title, String author, double price, boolean inStock){
        this.title = title;
        this.author = author;
        this.price = price;
        this.inStock = inStock;
    }


    public void showInfo(){
        String availability = "";

        if(inStock){
            availability = "Còn hàng.";
        } else {
            availability = "Hét hàng.";
        }

        System.out.println(
            this.title 
            + " của tác giả " + this.author 
            + ". Giá niêm yết: " + this.price 
            + ". Tình trạng: " + availability);
    }

    public double applyDiscount(double percent){
        return price = price - (price * percent / 100);
    }
}