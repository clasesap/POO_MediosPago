public abstract class MedioPago {
    private double monto;
    private String moneda;
    private String titular;

    //constructor
    public MedioPago (double _monto, String _moneda, String _titular){
        setMonto(_monto);
        setMoneda(_moneda);
        setTitular(_titular);
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        if(monto <= 0){
            throw new IllegalArgumentException("El monto debe ser mayor a cero. recibido" + monto);
        }
        this.monto = monto;
    }

    public String getMoneda() {
        return moneda;
    }

    public void setMoneda(String moneda) {
        if (moneda == null || moneda.isBlank()){
            throw new IllegalArgumentException("La moneda no puede estar vacia");
        }
        this.moneda = moneda.toUpperCase();
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    // metodo abstracto -> contrato
    public abstract boolean procesarPago();

    //metodo compartido por todas las clases
    public String resumen(){
        return String.format("[%s] %s - $s %.2f", getClass().getSimpleName(), getTitular(), getMoneda(), getMonto());
    }

    
} 

