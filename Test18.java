public class  Test18
{

    static 
    {
        System.out.println("Static block: y = " + y);
        y = 20;
    }

    static int y = 10;

    public static void main(String[] args) 
    {
        System.out.println("Main: y = " + y);
    }
}
