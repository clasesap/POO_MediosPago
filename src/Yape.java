public class Yape extends MedioPago { //herencia
    private String numeroCelular;

    public Yape(double _monto,  String _titular, String _numeroCelular) {
        super(_monto, "PEN", _titular);
        setNumeroCelular(_numeroCelular);
        
    }

    @Override
    public boolean procesarPago() {
        System.out.printf("[YAPE] Enviando S/ %.2f de %s al celular %s. %n", 
            getMonto(), getTitular(), getNumeroCelular()
        );
        System.out.println("[Yape] - Pago Procesado via billetear digital");
        return true;
    }
 
    public String getNumeroCelular() {
        return numeroCelular;
    }

    public void setNumeroCelular(String numeroCelular) {
        // validar
        if(!numeroCelular.matches("/9\\d{8}/gm")){
            throw new IllegalArgumentException("Número de telefono inválido: " + numeroCelular);
        }
        this.numeroCelular = numeroCelular;
    }   
}
