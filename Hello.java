 class Human 
{
  private int age;
  private String name ;

  
  public Human(){  //default constructor
    age = 12;
    name = "Navin";
  }


  public Human(int age,String name){  //Parameterized constructor
        this.age=age;
        this.name=name;
  }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

  


}

public class Hello
{

    public static void main(String args[])
    
    { 
      Human obj = new Human();
      Human obj2 = new Human(2,"Shaz");
      System.out.println(obj.getName() + " : " + obj.getAge());
      System.out.println(obj2.getName() + " : " + obj2.getAge());
      obj.setAge(24);
      obj.setName("Nimas");

      System.out.println(obj.getName() + " : " + obj.getAge());

      

      }

        
}
