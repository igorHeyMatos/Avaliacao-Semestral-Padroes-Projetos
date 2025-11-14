public class RelatorioDiario implements iRelatorio {

    @Override
    public void preparar() {
        System.out.println("Coletando dados do dia...\n- Analisando métricas rápidas e definindo formato diário...");
    }

    @Override
    public void gerar() {
        System.out.println("Gerando Relatório Diário...");
    }
}
