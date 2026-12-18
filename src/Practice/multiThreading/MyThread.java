package Practice.multiThreading;

public class MyThread extends Thread {
	@Override
	public void run() {
		for (int i = 0; i < 12; i++) {
			System.out.println("Aryan ");
		}
		try {
			Thread.sleep(10000);
			// Thread.sleep(10000, 15);

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		for (int i = 0; i < 12; i++) {
			System.out.println("Ayush ");
		}
	}

}
