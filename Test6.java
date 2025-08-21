
class Singleton 
{
    private static Singleton instance;//1000x

    static 
	{
        instance = new Singleton();//1000x
        System.out.println("Static Block: Singleton Instance Created");
    }

    private Singleton() 
	{
        System.out.println("Constructor: Singleton Object Created");
    }

    public static Singleton getInstance() 
	{
        return instance;
    }

	public void greet()
	{
		System.out.println("Hello Everyone!!!");
	}
}

public class Test6
{
    public static void main(String[] args) 
	{
        System.out.println("Main Method");
        Singleton obj1 = Singleton.getInstance();
		obj1.greet();        
    }
}
