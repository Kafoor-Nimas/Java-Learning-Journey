class Computer
{
  public void playMusic()
  {
    System.out.println("Playing music");

  }

  public String getMePen(int cost)
  {
    if(cost > 10)
    {
      return "I will give you a pen";
    }
    else
    {
      return "I will not give you a pen";
  }
}
}

public class Hello
{

    public static void main(String args[])
    
    { 

      Computer obj = new Computer();
      obj.playMusic();
      String str = obj.getMePen(15);
      System.out.println(str);

      }

        
}
