class Calculator
{
  public int add(){
    System.out.println("Addition");
    return 0;
}
}
public class Hello
{

    public static void main(String args[])
    
    {

      Calculator calc = new Calculator();

      int result = calc.add();
      System.out.println("Result: " + result);

      }

        
}
