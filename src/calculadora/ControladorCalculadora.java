package calculadora;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ControladorCalculadora {

    private ModeloCalculadora model = new ModeloCalculadora();

    @FXML
    private TextField txtN1;
    @FXML
    private TextField txtN2;

    @FXML
    private Button btnSumar;
    @FXML
    private Button btnRestar;
    @FXML
    private Button btnMultiplicar;
    @FXML
    private Button btnDividir;
    @FXML
    private Button btnLimpiar;

    @FXML
    private Label lblSalida;

    @FXML
    private void sumar(){
        double N1=Double.parseDouble(txtN1.getText());
        double N2=Double.parseDouble(txtN2.getText());
        double resultado=model.sumar(N1,N2);
        lblSalida.setText(String.valueOf(resultado));
        lblSalida.setText(String.valueOf(resultado));
    }

    @FXML
    private void restar(){
        double N1=Double.parseDouble(txtN1.getText());
        double N2=Double.parseDouble(txtN2.getText());
        double resultado=model.restar(N1,N2);
        lblSalida.setText(String.valueOf(resultado));
    }

    @FXML
    private void multiplicar(){
        double N1=Double.parseDouble(txtN1.getText());
        double N2=Double.parseDouble(txtN2.getText());
        double resultado=model.multiplicar(N1,N2);
        lblSalida.setText(String.valueOf(resultado));
    }

    @FXML
    private void dividir(){
        double N1=Double.parseDouble(txtN1.getText());
        double N2=Double.parseDouble(txtN2.getText());
        if (N2 == 0) {
            lblSalida.setText("No se puede dividir para 0");
            return;
        }
        double resultado=model.dividir(N1,N2);
        lblSalida.setText(String.valueOf(resultado));
    }

    @FXML
    private void limpiar(){
        txtN1.clear();
        txtN2.clear();
    }
}
