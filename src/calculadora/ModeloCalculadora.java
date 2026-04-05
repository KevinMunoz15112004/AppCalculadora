package calculadora;

public class ModeloCalculadora {

    public double sumar(Double N1,Double N2){
        return N1+N2;
    }

    public double restar(Double N1, Double N2){
        return N1-N2;
    }

    public double multiplicar(Double N1, Double N2){
        return N1*N2;
    }

    public double dividir(Double N1, Double N2){
        if(N2==0){
            return 0;
        }
        return N1/N2;
    }
}
