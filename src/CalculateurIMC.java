import java.text.NumberFormat;

public class CalculateurIMC {
    double poids = 55;
    double taille= 1.77;
    double imc = Math.round((poids/ (taille*taille))*100.0)/100.0 ;
}
