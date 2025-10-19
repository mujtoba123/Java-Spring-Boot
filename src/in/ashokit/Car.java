package in.ashokit;

public class Car{

	public void drive() {
		
		//boolean status = super.start();
		Engine eng = new Engine();
		boolean status = eng.start();
		
		if(status) {
			System.out.println("Now start the journey...");
		}else {
			System.out.println("Engine fault");
		}
	}
}
