class Fruit{
    void showFruit(){
        System.out.println("Sweet taste");
    }
}
class Mango extends Fruit{
    void showMango(){
        System.out.println("Mango are juicy");
    }
}
class SingleInheritance_R{
    public static void main(String[]args){
        Mango m = new Mango();
        m.showFruit();
        m.showMango();
        
    }
}