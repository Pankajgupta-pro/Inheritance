class Mother{
    void showMother(){
        System.out.println("height above 6 ft");

    }
}
class Girl extends Mother{

}

class Boy extends Mother{

}
class HieraricalInheritance_R{
    public static void main(String [] args){
        Girl g = new Girl();
        Boy b = new Boy();
        g.showMother();
        b.showMother();

    }
}