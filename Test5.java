class Demo
{
  public static final int VALUE;

    static 
    {
        VALUE = 50;
        System.out.println("Value is : " + VALUE);
    }
}
class Test5
{
	public static void main(String[] args)
	{
       System.out.println("Main Method VALUE = " + Demo.VALUE);
    }
}