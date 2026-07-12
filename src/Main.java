import java.util.Scanner;

public class Main {
    private static final double EPSILON = 1.0E-10;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Nhập số lượng hình chữ nhật: ");
            int size = Integer.parseInt(input.nextLine());

            Rectangle[] rectangles = new Rectangle[size];
            for (int i = 0; i < size; i++) {
                System.out.println("Rectangle #" + (i + 1) + ": ");
                System.out.print("Width: ");
                double width = Double.parseDouble(input.nextLine());
                System.out.print("Height: ");
                double height = Double.parseDouble(input.nextLine());
                rectangles[i] = new Rectangle(width, height);
                System.out.println();
            }

            for (Rectangle rectangle : rectangles) {
                System.out.println(rectangle);
            }
            System.out.println();

            double largestArea = getMaxArea(rectangles);
            int countLargestArea = countRectanglesWithSameLargestArea(rectangles, largestArea);

            if (countLargestArea > 1) {
                System.out.println("There are " + countLargestArea + " rectangles with the largest area.");
            }

            System.out.print("Largest area = " + largestArea);
            for (int i = 0; i < size; i++) {
                if (Math.abs(rectangles[i].getArea() - largestArea) < EPSILON) {
                    System.out.println(
                            " (Rectangle " + (i + 1) + ": width=" + rectangles[i].getWidth() +
                            ", height=" + rectangles[i].getHeight() + ")"
                    );
                }
            }
        }
    }

    public static double getMaxArea(Rectangle[] rectangles) {
        double largestArea = rectangles[0].getArea();

        for (Rectangle rectangle : rectangles) {
            if (rectangle.getArea() > largestArea) {
                largestArea = rectangle.getArea();
            }
        }
        return largestArea;
    }

    public static int countRectanglesWithSameLargestArea(Rectangle[] rectangles, double largestArea) {
        int count = 0;

        for (Rectangle rectangle : rectangles) {
            if (Math.abs(rectangle.getArea() - largestArea) < EPSILON) {
                count++;
            }
        }
        return count;
    }
}
