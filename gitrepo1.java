public class main{
    void msg(){
        System.out.println("now we can start");
    }
    public static void main(String[] args){
        System.out.println("hello world");
        main myobj = new main();
        myobj.msg();

    }
}