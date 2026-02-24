package pk;
class P  // P parent/base/super class
{
	void f1()
	{
		System.out.println("f1 method");
	}
}
	class C extends P
	{
		void f2()
		{
			System.out.println("f2 method");
		}
	}
// driver class
	public class SingleInheritance{
		public static void main(String[]arg) {
			P ob=new P();
			ob.f1();
			C obj=new C();
			 obj.f1();
			 obj.f2();
		}
	}
