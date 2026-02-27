public class Rectangle_10 {
    private int width;
    private int length;
    private int area;
    private int perimeter;

    public void setWidth(int w) { this.width = w; }
    public void setLength(int l) { this.length = l; }

    public int getWidth() { return width; }
    public int getLength() { return length; }

    public int getArea() {
        return length * width;
    }

    public int getPerimeter() {
        return (length * 2) + (width * 2);
    }
}