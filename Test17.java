class  Alpha        
{
   public static final int MAX_VALUE = access();//100

   static
	{
	   System.out.println("Static Block");
	}

    public static int access()
	{
		return 100;
	}

}
public class Test17
{
	public static void main(String[] args) 
	{
		System.out.println(Alpha.MAX_VALUE);
	}
}
