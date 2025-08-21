class Demo
{
  public static final int VALUE;

    public static void access() 
    {
        VALUE = 50;
        System.out.println("Value is :" + VALUE);
    }
}
class Test4
{
	public static void main(String[] args)
	{
        Demo.access();
    }
}
