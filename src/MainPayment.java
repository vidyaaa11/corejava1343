
public class MainPayment {
	public static void main(String[] args) {
		Googlepay g = new Googlepay();
		g.pay();
		
		Phonepay p = new Phonepay();
		p.pay();
	}

}
