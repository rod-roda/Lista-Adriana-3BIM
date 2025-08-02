public class Ponto3D extends Ponto2D {
    private double z;
    
    public Ponto3D(){
    }

    public Ponto3D(int x, int y, int z) {
        super(x, y);
        this.z = z;
    }

    public Ponto3D(float x, float y) {
        super(x, y);
        this.z = z;
    }

    public Ponto3D(double x, double y) {
        super(x, y);
        this.z = z;
    }

    public Ponto3D(Ponto3D ponto) {
        super(ponto.getX(), ponto.getY());
        this.z = ponto.getZ();
    }

    public double getZ(){
        return this.z;
    }

    public void setZ(double z){
        this.z = z;
    }

    @Override
    public double getX() {
        return super.getX();
    }

    @Override
    public double getY() {
        return super.getY();
    }

    @Override
    public void setX(double x) {
        super.setX(x);
    }

    @Override
    public void setY(double y) {
        super.setY(y);
    }

    public double calcularDistancia(int x, int y, int z) {
        return Math.sqrt(Math.pow(this.getX() - x, 2) +
                        Math.pow(this.getY() - y, 2) +
                        Math.pow(this.getZ() - z, 2));
    }

    public double calcularDistancia(float x, float y, float z) {
        return Math.sqrt(Math.pow(this.getX() - x, 2) +
                        Math.pow(this.getY() - y, 2) +
                        Math.pow(this.getZ() - z, 2));
    }

    public double calcularDistancia(double x, double y, double z) {
        return Math.sqrt(Math.pow(this.getX() - x, 2) +
                        Math.pow(this.getY() - y, 2) +
                        Math.pow(this.getZ() - z, 2));
    }

    public double calcularDistancia(Ponto3D ponto) {
        return Math.sqrt(Math.pow(this.getX() - ponto.getX(), 2) +
                        Math.pow(this.getY() - ponto.getY(), 2) +
                        Math.pow(this.getZ() - ponto.getZ(), 2));
    }

    public double calcularDistancia(int x, int y, int z, int x2, int y2, int z2) {
        return Math.sqrt(Math.pow(x2 - x, 2) + Math.pow(y2 - y, 2) + Math.pow(z2 - z, 2));
    }

    public double calcularDistancia(float x, float y, float z, float x2, float y2, float z2) {
        return Math.sqrt(Math.pow(x2 - x, 2) + Math.pow(y2 - y, 2) + Math.pow(z2 - z, 2));
    }

    public double calcularDistancia(double x, double y, double z, double x2, double y2, double z2) {
        return Math.sqrt(Math.pow(x2 - x, 2) + Math.pow(y2 - y, 2) + Math.pow(z2 - z, 2));
    }

    public double calcularDistancia(Ponto3D ponto1, Ponto3D ponto2) {
        return Math.sqrt(Math.pow(ponto2.getX() - ponto1.getX(), 2) +
                        Math.pow(ponto2.getY() - ponto1.getY(), 2) +
                        Math.pow(ponto2.getZ() - ponto1.getZ(), 2));
    }

    @Override
    public String toString(){
        return "Coordenada X: " + this.getX() + "\nCoordenada Y: " + this.getY() + "\nCoordenada Z: " + this.getZ();
    }
}
