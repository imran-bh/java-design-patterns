package patterns;

public class FactoryPattern {
  public interface Shape {
    void draw();
  }
  
  public static class Circle implements Shape {
    public void draw() { System.out.println("Drawing Circle"); }
  }
  
  public static class Rectangle implements Shape {
    public void draw() { System.out.println("Drawing Rectangle"); }
  }
  
  public static Shape createShape(String type) {
    if ("circle".equalsIgnoreCase(type)) return new Circle();
    if ("rectangle".equalsIgnoreCase(type)) return new Rectangle();
    return null;
  }
}