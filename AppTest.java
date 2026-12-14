public class AppTest{
  public static void main(String[] args){
    int a=10,b=20;
    int sum=a+b;
    System.out.println("value of a:"+a);
    System.out.println("value of b:"+b);
    System.out.println("sum is"+sum);

  if(sum==30){
    System.out.println("test passed");
  }
    else{
      throw new RuntimeException("error");
    }}
}
