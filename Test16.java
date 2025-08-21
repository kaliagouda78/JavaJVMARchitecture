class  Alpha        
{
   public static final int MAX_VALUE = 100;

   static
	{
	   System.out.println("Static Block");
	}
}
public class Test16 
{
	public static void main(String[] args) 
	{
		System.out.println(Alpha.MAX_VALUE);
	}
}
