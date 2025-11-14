public class FabricaRelatorioEmergencial extends FabricaRelatorio {

    @Override
    protected iRelatorio construirRelatorio() {
        return new RelatorioEmergencial();
    }
}
