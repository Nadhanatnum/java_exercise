interface Resizable {
    void resize(int percent);
}

class Circle {
    protected double radius;
    
    public Circle(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Radius cannot be negative");
        }
        this.radius = radius;
    }
    
    public double getRadius() {
        return radius;
    }
}

class ResizableCircle extends Circle implements Resizable {
    public ResizableCircle(double radius) {
        super(radius);
    }
    
    @Override
    public void resize(int percent) {
        if (percent < 0) {
            throw new IllegalArgumentException("Resize percentage cannot be negative");
        }
        this.radius = this.radius * percent / 100.0;
    }
}


public class TestCircle {
    public static void main(String[] args) {
        try {
            ResizableCircle c1 = new ResizableCircle(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception caught: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected exception: " + e.getMessage());
        }

        try {
            ResizableCircle c2 = new ResizableCircle(5);
            c2.resize(-50);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception caught: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected exception: " + e.getMessage());
        }
    }
}
