public class RiscoConservador implements StrategyRisco {

    @Override
    public double calcularRisco(Cliente cliente) {
        return cliente.getPatrimonio() * 0.3 + cliente.getIdade() * 0.05;
    }
}
