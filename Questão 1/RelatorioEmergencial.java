public class RelatorioEmergencial implements iRelatorio {

    @Override
    public void preparar() {
        System.out.println("Coletando dados críticos em tempo real...\n- Priorizando métricas urgentes...");
    }

    @Override
    public void gerar() {
        System.out.println("Gerando Relatório Emergencial...");
    }
}
