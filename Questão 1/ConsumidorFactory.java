public class ConsumidorFactory {
    public static void main(String[] args) {

        FabricaRelatorio fabricaDiario = new FabricaRelatorioDiario();
        iRelatorio relatorioDiario = fabricaDiario.criarRelatorio();
        relatorioDiario.gerar();

        System.out.println("<---------------------->");

        FabricaRelatorio fabricaSemanal = new FabricaRelatorioSemanal();
        iRelatorio relatorioSemanal = fabricaSemanal.criarRelatorio();
        relatorioSemanal.gerar();

        System.out.println("<---------------------->");

        FabricaRelatorio fabricaEmergencial = new FabricaRelatorioEmergencial();
        iRelatorio relatorioEmergencial = fabricaEmergencial.criarRelatorio();
        relatorioEmergencial.gerar();
    }
}
