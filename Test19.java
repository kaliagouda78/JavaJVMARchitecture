class A 
{
    static 
    {
        System.out.println("Class A static block");
    }
}

public class Test19
{
    static 
    {
        System.out.println("Class StaticTrick static block");
    }

    public static void main(String[] args) 
    {
        System.out.println("Main method");
    }
}
