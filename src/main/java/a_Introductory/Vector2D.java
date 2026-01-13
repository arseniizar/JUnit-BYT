package a_Introductory;

public class Vector2D {
    public Integer x, y;

    Vector2D(Integer x, Integer y) {
        this.x = x;
        this.y = y;
    }

    /* Construct Vector2D from two points */
    Vector2D(Point p1, Point p2) {
        this.x = p2.x - p1.x;
        this.y = p2.y - p1.y;
    }

    public int dotProduct(Vector2D v) {
        // BUG FIX: Formula was (x*v.x) + (y*v.x). Changed second part to (y*v.y).
        return (x * v.x) + (y * v.y);
    }

    public boolean isOrthogonalTo(Vector2D v) {
        // BUG FIX: Orthogonal vectors have a dot product of 0, not -1.
        return (dotProduct(v) == 0);
    }
}
