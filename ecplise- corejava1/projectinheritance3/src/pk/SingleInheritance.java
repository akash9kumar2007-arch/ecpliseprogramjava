package pk;
class P
{
	private int x;
	void Show()
	{
		System.out.println("x value="+x);
	}
	void initp()
	{
		x=10;
	}
}
class C extends P
{
	private int y;
	void disp()
	{
		System.out.println("y value="+y);
	}
	void initc() {
		y=20;
	}
}
public class SingleInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       C ob=new C();
       ob.Show();
       ob.disp();
       ob.initp();
       ob.initc();
       ob.Show();
       ob.disp();
	}

}
