public class Point{
    int x;
    int y;
    char z;

    public Point() {
    }

    public Point(int x, int y, char z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public static int getX (Point p){
        return p.x;
    }
    public static int getY (Point p){
        return p.y;
    }
    public static int getZ (Point p){
        return p.z;
    }
}