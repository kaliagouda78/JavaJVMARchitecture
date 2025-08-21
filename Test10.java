class Demo 
{	
    static
	{   
		i = 100;
		System.out.println(i); // it will allow only initialize not  raed any value
	}

        static int i;
}

public class Test10
{
    public static void main(String[] args) 
	{
        System.out.println(Demo.i);
	}
}
