public class ArCondicionadoAdapter implements ControleUniversal {
    private final ArCondicionadoApi tv;

    public ArCondicionadoAdapter(ArCondicionadoApi tv) {
        this.tv = tv;
    }

    @Override
    public void ligar() { tv.ligarAr(); }

    @Override
    public void desligar() { tv.desligarAr(); }

    @Override
    public void aumentarVolume() { tv.aumentar(); }

    @Override
    public void diminuirVolume() { tv.reduzir(); }

}
