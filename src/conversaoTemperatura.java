import java.util.Scanner;

public class conversaoTemperatura {

    double Celsius;
    double fahrenheit;
    double kelvin;

    public void receberDados() {

        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite a temperatura em Celsius: ");
        Celsius = leitor.nextDouble();

        calcularCelsiusParaKelvinEFahrenheit();

    }
    public void calcularCelsiusParaKelvinEFahrenheit() {

        //Cálculo para fahrenheit;
        fahrenheit = (Celsius * 1.8) + 32;

        //Cálculo para Kelvin;
        kelvin = (Celsius + 273.15);

        mostrarResultados();

    }
    public void mostrarResultados(){

        // System.out.println("Sua conversão é:");

        System.out.println (Celsius +" ºC " + " equivalem a :" );
        System.out.println (fahrenheit + " Fahrenheit.");
        System.out.println (kelvin + " Kelvin.");

    }



}
