
abstract class animal
{
  int age;
  abstract void sound();
  void sleep()
  {
   System.out.println("sleeping");
  }
}
class cat extends animal
{
  void sound()
  {
   System.out.println("meow..");
  }
}
class abs
{
  public static void main(String[] args)
  {
   cat c = new cat();
   c.sound();
   c.sleep();
   c.age=21;
   System.out.println(c.age);
  }
}
