public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double area() {
        return width * height;
    }

    public double perimeter() {
        return 2 * (width + height);
    }

    public boolean isSquare() {
        return width == height;
    }

    public void showInfo() {
        String isSquare = "";

        if(isSquare()){
            isSquare = ". Là hình vuông";
        } else{
            isSquare = ". Không phải hình vuông";
        }

        System.out.println(
                "Hình có diện tich: " + area() + ". Chu vi: " + perimeter() + isSquare
        );
    }
}
