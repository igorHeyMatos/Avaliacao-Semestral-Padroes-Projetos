public abstract class FabricaRelatorio {

    public iRelatorio criarRelatorio() {
        iRelatorio relatorio = construirRelatorio();
        relatorio.preparar();
        return relatorio;
    }

    protected abstract iRelatorio construirRelatorio();
}
