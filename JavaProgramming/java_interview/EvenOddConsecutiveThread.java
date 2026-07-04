package java_interview;

public class EvenOddConsecutiveThread {
	int counter = 1;
	static int N;

	public void printOddNum() {
		synchronized (this) {
			while (counter < N) {
				while (counter % 2 == 0) {
					try {
						wait();
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
				System.out.println(counter + "");
				counter++;
				notify();
			}
		}
	}

	public void printEvenNum() {
		synchronized (this) {
			while (counter < N) {
				while (counter % 2 == 1) {
					try {
						wait();
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
				System.out.println(counter + "");
				counter++;
				notify();
			}

		}
	}

	public static void main(String[] args) {
		N = 10;
		EvenOddConsecutiveThread eot = new EvenOddConsecutiveThread();
		Thread t1 = new Thread(new Runnable() {

			@Override
			public void run() {
				// TODO Auto-generated method stub
				eot.printEvenNum();
			}
		});

		Thread t2 = new Thread(new Runnable() {

			@Override
			public void run() {
				// TODO Auto-generated method stub
				eot.printOddNum();
			}
		});
		t1.start();
		t2.start();
	}

}
