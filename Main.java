abstract class Shape{
    abstract void area();
}
class Circle extends Shape{
        double r;
        Circle(double r){
            this.r=r;
        }
        public void area(){
            System.out.println(Math.PI * r * r);
        }
    }
    public class Main {
         public static void main(String[] args) {
           Shape s = new Circle(3.0);
           s.area();
         }
    }