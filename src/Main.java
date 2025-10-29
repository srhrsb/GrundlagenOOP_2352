public class Main {


    public static void main(String[] args){
        //Datentyp  Bezeichner  Instanz/Objekt
        Computer    atariSt = new Computer( 32, 2000, "red");
        Computer amiga = new Computer( 1, 7 );
        Computer c64 = new Computer(1, "grey");
        System.out.println("Ram von c64: " + c64.getRam());
        c64.setRam(2);
        System.out.println("Ram von c64: " + c64.getRam());

    }


}
