public class FabricaRelatorioDiario extends FabricaRelatorio {

    @Override
    protected iRelatorio construirRelatorio() {
        return new RelatorioDiario();
    }
}
