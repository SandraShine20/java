package hai;

public class circle implements fig {
    int r;

    public circle(int rad) {
        r = rad;
    }

    public void area() {
        System.out.println("Area of circle: " + (3.14 * r * r));
    }
}
