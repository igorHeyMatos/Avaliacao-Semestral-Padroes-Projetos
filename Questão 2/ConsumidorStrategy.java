public class ConsumidorStrategy {
    public static void main(String[] args) {

        Cliente igor = new Cliente("Igor", 20, 300000);

        CalculadoraPerfilRisco calculadora = new CalculadoraPerfilRisco();

        calculadora.setEstrategia(new RiscoAgressivo());
        System.out.println("Risco agressivo: " + calculadora.calcular(igor));

        System.out.println("<----------------->");

        calculadora.setEstrategia(new RiscoModerado());
        System.out.println("Risco moderado: " + calculadora.calcular(igor));

        System.out.println("<----------------->");

        calculadora.setEstrategia(new RiscoConservador());
        System.out.println("Risco conservador: " + calculadora.calcular(igor));

    }
}
