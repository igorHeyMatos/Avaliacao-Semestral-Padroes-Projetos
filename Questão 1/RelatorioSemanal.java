public class RelatorioSemanal implements iRelatorio {

    @Override
    public void preparar() {
        System.out.println("Coletando dados da semana...\n- Priorizando métricas acumuladas...");
    }

    @Override
    public void gerar() {
        System.out.println("Gerando Relatório Semanal...");
    }
}
