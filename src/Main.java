public class Main {
    public static void main (String[] args){
        HelloWorldPlus h =new HelloWorldPlus();
        CalculatriceBase cb = new CalculatriceBase();
        ConvertisseurTemperature ct = new ConvertisseurTemperature();
        var imc = new CalculateurIMC();
        System.out.println("========Informations Personnelles======");
        System.out.println("Je m'appelle "+ h.prenom +" "+ h.nom +". \nJ'ai "+ h.age +" ans et Je suis "+ h.profession);

        System.out.println("=======Opérations=======");
        System.out.println("L'addition de "+ cb.a+ " et "+ cb.b + " est égale à: "+ cb.addition);
        System.out.println("La Soustraction de "+ cb.a+ " et "+ cb.b + " est égale à: "+ cb.soustraction);
        System.out.println("La Multiplication "+ cb.a+ " et "+ cb.b + " est égale à: "+ cb.multiplication);
        System.out.println("La Division de "+ cb.a+ " et "+ cb.b + " est égale à: "+ cb.division);

        System.out.println("=====Conversions=====");
        System.out.println(ct.celcius + "° Celcius est égale à \n"+ ct.fahrenheit+ "F Fahrenheit et \n"+ ct.kelvin +"K Kelvin");


        System.out.println("=====Calculateur IMC=====");
        System.out.println("L'indice de Masse Corporel est égale à: "+ imc.imc);
    }
}