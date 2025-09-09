package hai;

public class triangle implements fig {
    int b, h;

    public triangle(int base, int height) {
        b = base;
        h = height;
    }

    public void area() {
        System.out.println("Area of triangle: " + (0.5 * b * h));
    }
}

