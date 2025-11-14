public class RiscoAgressivo implements StrategyRisco {

    @Override
    public double calcularRisco(Cliente cliente) {
        return cliente.getPatrimonio() * 0.8 + cliente.getIdade() * 0.2;
    }
}
