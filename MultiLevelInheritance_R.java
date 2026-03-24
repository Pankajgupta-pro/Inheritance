class GrandParent{
    void showGrand(){
        System.out.println("HONEST");
    }
}
class Father extends GrandParent{
    void showFather(){
        System.out.println("Brave");
    }
}
class Son extends Father{
    void showSon(){
        System.out.println("Intelligent");
    }
}
class MultiLevelInheritance_R{
    public static void main(String[]args){
        Son s = new Son();
        s.showGrand();
        s.showFather();
        s.showSon();

    }
}