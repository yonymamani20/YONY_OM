package pe.edu.upeu.claseinterna;

public class clasesExterna {
    int a,b;
        class ClaseInterna1  {
        double r;
        double sumar(){
            return a+b;
        }
    }
    class ClaseInterna2 {
        double r;
        double restar(){
             r=a-b;
            return r;
        }
    }
}
class ClassExterna2{
    public static void main(String[] args) {
        clasesExterna   ce= new clasesExterna();
        ce.a=10;
        ce.b=20;
        clasesExterna.ClaseInterna1 ci1=ce.new ClaseInterna1();
        System.out.println(ci1.sumar());
        clasesExterna.ClaseInterna2 ci2=ce.new ClaseInterna2();
        ci2.restar();
        System.out.println(ci2.r);

    }
}
