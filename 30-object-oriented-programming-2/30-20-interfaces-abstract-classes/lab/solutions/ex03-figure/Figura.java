public abstract class Figura {

    public abstract double area();

    public abstract String nome();

    public void stampaArea() {
        System.out.println(nome() + ": area = " + area());
    }
}
