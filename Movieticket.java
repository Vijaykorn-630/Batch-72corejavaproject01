package in.langfun;

public class Movieticket {
	//static varibles
	 static String cusName="vijay";
	 static int cusid=3;
	//instance varible
	String mname;
	int mid;
	int mcost;
	void call()
	{
		Movieticket m=new Movieticket();
		System.out.println("movie cost:"+mcost);
		System.out.println("movie id:"+mid);
		System.out.println("movie name:"+mname);
		System.out.println("2 movie**********8");
		System.out.println("2 movie cost:"+mcost);
		System.out.println("2movie :"+mid);
		System.out.println("2 movie name:"+mname);

	}

	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println("customer name:"+cusName);
		System.out.println("cusmtomer id:"+cusid);
		Movieticket m=new Movieticket();
		m.mcost=150;
		m.mid=123;
		m.mname="v";
		m.call();
		Movieticket m1=new Movieticket();
		m1.mcost=150;
		m1.mid=12345;
		m1.mname="e";

		

	}

}
