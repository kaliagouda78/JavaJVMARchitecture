
class  Alpha        
{
   public static final int A;//0

   static
   {
     print();
	 A = 100;
   }

   public static void print()
   {
     System.out.println("Default value :"+A);
   }
}
public class Test12 
{
	public static void main(String[] args) 
	{
		System.out.println("User value :"+Alpha.A);
	}
}
