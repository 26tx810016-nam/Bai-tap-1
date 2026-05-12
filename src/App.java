import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        
        System.out.println("----------------- Bài 1 ----------------");

        Book b1 = new Book("Kinh van hoa", "Nguyen Nhat Anh", 10000, true);
        Book b2 = new Book("Song đoi hanh phuc", "Dale Carnegie", 21000, false);
        Book b3 = new Book("Muoi mot phut", "Paulo Coelho", 18000, true);

        Book bookList[] = {b1,b2,b3};

       for (Book book : bookList) {
            book.applyDiscount(10);
            book.showInfo();
        }

        System.out.println("----------------- Bài 2 ----------------");

        Rectangle r1 = new Rectangle(18, 27);
        Rectangle r2 = new Rectangle(30, 30);

        Rectangle[] rectList = {r1, r2};
        for (Rectangle r : rectList) {
            r.showInfo();
        }

        System.out.println("----------------- Bài 3 ----------------");

        Circle circleList[] = new Circle[5];

        circleList[0] = new Circle(2.6);
        circleList[1] = new Circle(6.4);
        circleList[2] = new Circle(4.7);
        circleList[3] = new Circle(1.2);
        circleList[4] = new Circle(4.5);

        double areaSum = 0;

        for (Circle circle : circleList) {
            areaSum += circle.area();
        }
        System.out.println("Tổng diện tích của 5 hình tròn là: " + areaSum);
    }
}
