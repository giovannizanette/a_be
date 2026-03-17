public class Conversor {

    // Método que converte Celsius para Fahrenheit
    public double converter(double celsius) {
        return (celsius * 9/5) + 32;
    }

    // Método que converte horas e minutos para total em minutos
    public int converter(int horas, int minutos) {
        return (horas * 60) + minutos;
    }

    public static void main(String[] args) {

        Conversor conversor = new Conversor();

        // Exemplo 1: Celsius para Fahrenheit
        double temperaturaCelsius = 25.0;
        double temperaturaFahrenheit = conversor.converter(temperaturaCelsius);

        System.out.println("Celsius: " + temperaturaCelsius + "°C");
        System.out.println("Fahrenheit: " + temperaturaFahrenheit + "°F");

        System.out.println();

        // Exemplo 2: Horas e minutos para minutos totais
        int horas = 2;
        int minutos = 30;
        int totalMinutos = conversor.converter(horas, minutos);

        System.out.println(horas + " horas e " + minutos + " minutos = " + totalMinutos + " minutos");
    }
}