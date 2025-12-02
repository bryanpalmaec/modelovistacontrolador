package modelos;

public class Rectangulo {
    private int Altura;
    private int Base;
    public  Rectangulo(){

    }
    public Rectangulo(int Altura, int Base){
        this.Altura = Altura;
        this.Base = Base;
    }
    public int getAltura() {
        return Altura;
    }

    public void setAltura(int altura) {
        Altura = altura;
    }

    public int getBase() {
        return Base;
    }

    public void setBase(int base) {
        Base = base;
    }
    //implementamos un metodo donde vamos a calcular el area del rectangulo
    public double calcularArea(){
        return (double) (this.Base * this.Altura);
    }
}
