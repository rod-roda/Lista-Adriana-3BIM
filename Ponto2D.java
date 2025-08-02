public class Ponto2D {
   private double x;
   private double y;

   public Ponto2D() {
   }

   public Ponto2D(int x, int y) {
      this.x = (double)x;
      this.y = (double)y;
   }

   public Ponto2D(float x, float y) {
      this.x = (double)x;
      this.y = (double)y;
   }

   public Ponto2D(double x, double y) {
      this.x = x;
      this.y = y;
   }

   public Ponto2D(Ponto2D ponto) {
      this.x = ponto.getX();
      this.y = ponto.getY();
   }

   public double getX() {
      return this.x;
   }

   public double getY() {
      return this.y;
   }

   public void setX(double x) {
      this.x = x;
   }

   public void setY(double y) {
      this.y = y;
   }

   public double calcularDistancia(int x, int y) {
      return (double)Math.abs(x - y);
   }

   public double calcularDistancia(float x, float y) {
      return Math.abs((double)x - y);
   }

   public double calcularDistancia(double x, double y) {
      return Math.abs(x - y);
   }

   public double calcularDistancia(Ponto2D ponto) {
      return Math.abs(ponto.getX() - ponto.getY());
   }

   public double calcularDistancia(int x, int y, int x2, int y2) {
      return Math.sqrt(Math.pow(x2 - x, 2) + Math.pow(y2 - y, 2));
   }

   public double calcularDistancia(float x, float y, float x2, float y2) {
      return Math.sqrt(Math.pow(x2 - x, 2) + Math.pow(y2 - y, 2));
   }

   public double calcularDistancia(double x, double y, double x2, double y2) {
      return Math.sqrt(Math.pow(x2 - x, 2) + Math.pow(y2 - y, 2));
   }

   public double calcularDistancia(Ponto2D ponto1, Ponto2D ponto2) {
      return Math.sqrt(Math.pow(ponto2.getX() - ponto1.getX(), 2) + Math.pow(ponto2.getY() - ponto1.getY(), 2));
   }

   public String toString(){
      return "Coordenada X: " + this.x + "\nCoordenada Y: " + this.y;
   }
}
