public class Test {
    public static void main(String[] args) {
        // Shape Test
        Shape shape = new Shape();
        System.out.println(shape);

        shape = new Shape("red", false);
        System.out.println(shape);

        // Circle Test
        Circle circle = new Circle();
        System.out.println(circle);

        circle = new Circle(3.5);
        System.out.println(circle);

        circle = new Circle(3.5, "indigo", false);
        System.out.println(circle);

        // Rectangle Test
        Rectangle rectangle = new Rectangle();
        System.out.println(rectangle);

        rectangle = new Rectangle(2.3, 5.8);
        System.out.println(rectangle);

        rectangle = new Rectangle(2.5, 3.8, "orange", true);
        System.out.println(rectangle);

        // Square Test
        Square square = new Square();
        System.out.println(square);

        square = new Square(2.3);
        System.out.println(square);

        square = new Square(5.8, "yellow", true);
        System.out.println(square);
    }
}

// Console
// A Shape with color of green and filled
// A Shape with color of red and not filled
// A Circle with radius=1.0, which is a subclass of A Shape with color of green
// and filled
// A Circle with radius=3.5, which is a subclass of A Shape with color of green
// and filled
// A Circle with radius=3.5, which is a subclass of A Shape with color of indigo
// and not filled
// A Rectangle with width=1.0 and length=1.0, which is a subclass of A Shape
// with color of green and filled
// A Rectangle with width=2.3 and length=5.8, which is a subclass of A Shape
// with color of green and filled
// A Rectangle with width=2.5 and length=3.8, which is a subclass of A Shape
// with color of orange and filled
// A Square with side=1.0, which is a subclass of A Rectangle with width=1.0 and
// length=1.0, which is a subclass of A Shape with color of green and filled
// A Square with side=2.3, which is a subclass of A Rectangle with width=2.3 and
// length=2.3, which is a subclass of A Shape with color of green and filled
// A Square with side=5.8, which is a subclass of A Rectangle with width=5.8 and
// length=5.8, which is a subclass of A Shape with color of yellow and filled
