public class FabricaRelatorioSemanal extends FabricaRelatorio {

    @Override
    protected iRelatorio construirRelatorio() {
        return new RelatorioSemanal();
    }
}
