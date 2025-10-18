public class PerfilMedico {
    /**(atributos de la clase)*/
    private String primerNombre;
    private String apellido;
    private String sexo;
    private int diaFecha;
    private int mesFecha;
    private int anioFecha;
    private double altura;
    private double peso;

    /**Constructor /**Constructor,reservamos espacio de memoria mediante constructor*/
    public PerfilMedico() {
    }
    /**encpsulaminto,metodos para acceder a las variables */
    public String getPrimerNombre() {
        return primerNombre;
    }

    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public int getDiaFecha() {
        return diaFecha;
    }

    public void setDiaFecha(int diaFecha) {
        this.diaFecha = diaFecha;
    }

    public int getMesFecha() {
        return mesFecha;
    }

    public void setMesFecha(int mesFecha) {
        this.mesFecha = mesFecha;
    }

    public int getAnioFecha() {
        return anioFecha;
    }

    public void setAnioFecha(int anioFecha) {
        this.anioFecha = anioFecha;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    /**METODOS DEL PROGRAMADOR*/

    public int calcularEdad(int anioActual){
        return anioActual-this.anioFecha;
    }

    public double calcularFrecuenciaMaxima(int anioActual){
        var edadActual=calcularEdad(anioActual);
        var frecuenciaMaxima=220-edadActual;
        return frecuenciaMaxima;
    }

    public double[] calcularFrecuenciaEsperada(int anioActual){
        var rangoFrecuanciaMinimo= calcularFrecuenciaMaxima(anioActual)*0.5;
        var rangoFrecuanciaMaximo= calcularFrecuenciaMaxima(anioActual)*0.85;
        var rangoValorIdeal=(rangoFrecuanciaMaximo+rangoFrecuanciaMinimo)/2;
        return new double[]{rangoFrecuanciaMaximo,rangoFrecuanciaMinimo,rangoValorIdeal};
    }

    public void indiceMasaCorporal(){
        System.out.println("+++++++++++++++++++++++");
        System.out.println("TABLA DE VALORES");
        System.out.println("BAJO PESO: (18.5 O MENOS)");
        System.out.println("PESO NORMAL: (ENTRE 18.5-24.9)");
        System.out.println("SOBRE PESO: (ENTRE 25-29.9)");
        System.out.println("OBESO: (30 O MAS)");
        System.out.println("+++++++++++++++++++++++");
    }

    public double calcularIndiceMasaCorporal() {
        var valor=this.peso / Math.pow(this.altura, 2);
        if (valor<18.5) System.out.println("PESO BAJO");
        else if (valor>=18.5&&valor<25) System.out.println("PESO NORM<L");
       else if (valor>=25&&valor<29.9) System.out.println("SOBRE PESO");
        else if (valor>=30) System.out.println("ES OBESO");
        return valor;
    }



}
