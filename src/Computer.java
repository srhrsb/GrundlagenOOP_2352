public class Computer {

    private int ram;
    private int cpu;
    private String color;

    //Konstruktor
    public Computer( int ram, int cpu){
        this.ram = ram;
        this.cpu = cpu;
        this.color = "black";
    }

    public Computer( int ram, int cpu, String color){
        this.ram = ram;
        this.cpu = cpu;
        this.color = color;
    }

    public Computer( int ram, String color){
        this.ram = ram;
        this.cpu = 8;
        this.color = color;
    }

    public void setRam( int ram ){
        //Verhindern von negativen ram Werten oder 0
        if(ram <=0 ){
            System.err.println("Illegal Argument");
            return;
        }

        this.ram = ram;
    }

  public void setCpu(int cpu) {
            this.cpu = cpu;
        }

   public void setColor(String color) {
            this.color = color;
    }

    public int getRam(){
        return this.ram;
    }

    public int getCpu() {
        return cpu;
    }

    public String getColor() {
        return color;
    }
}
