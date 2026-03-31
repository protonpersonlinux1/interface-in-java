interface interfaceNew {
    /*
    Will treat as mabstract method
     */

    public void method1();

    public void method2();
}
    /*
    This class must have to implement all abstract methods
    else compilation error
    remove one method to see err
     */
class Interface implements interfaceNew {
    public void method1() {
        System.out.println("hi");
    }

    public void method2() {
        System.out.println("hi");
    }

    public static void main(String[] args){
        interfaceNew obj = new Interface();
        obj.method1();
        obj.method2();
    }
}