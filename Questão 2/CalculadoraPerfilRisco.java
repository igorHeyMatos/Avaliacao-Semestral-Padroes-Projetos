public class CalculadoraPerfilRisco {

    private StrategyRisco estrategia;

    public void setEstrategia(StrategyRisco estrategia) {
        this.estrategia = estrategia;
    }

    public double calcular(Cliente cliente) {
        if (estrategia == null) {
            throw new IllegalStateException("Nenhuma estratégia de risco definida!");
        }
        return estrategia.calcularRisco(cliente);
    }
}
