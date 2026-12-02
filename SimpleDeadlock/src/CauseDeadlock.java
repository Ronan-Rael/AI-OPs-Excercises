public class CauseDeadlock {

	// This represents one fork.
	// Each fork acts as a lock that a diner must acquire.
	static class Fork {
		private final String name;

		Fork(String name) {
			this.name = name;
		}

		@Override
		public String toString() {
			return name;
		}
	}

	// This represents one diner.
	// Implementing Runnable means this object can be run by a Thread.
	static class Diner implements Runnable {
		private final String name;
		private final Fork leftFork;
		private final Fork rightFork;

		Diner(String name, Fork leftFork, Fork rightFork) {
			this.name = name;
			this.leftFork = leftFork;
			this.rightFork = rightFork;
		}

		@Override
		public void run() {
			// A synchronized block locks the first fork.
			// No other diner can use this fork until the block finishes.
			synchronized (leftFork) {
				System.out.println(name + " picked up " + leftFork);

				try {
					// Sleep pauses this diner for a short time.
					// This gives the other diner time to pick up a fork.
					Thread.sleep(100);
				} catch (InterruptedException e) {
					// Restore the thread's interrupted status if sleeping stops.
					Thread.currentThread().interrupt();
					return;
				}

				// The diner now tries to lock the second fork.
				// The second diner is holding this fork in this example.
				synchronized (rightFork) {
					System.out.println(name + " picked up " + rightFork
							+ " and started eating");
				}
			}

			// This line is reached only after the diner acquires both forks
			// and leaves the synchronized blocks.
			System.out.println(name + " finished eating");
		}
	}

	public static void main(String[] args) {
		// Create two separate fork objects.
		Fork fork1 = new Fork("Fork 1");
		Fork fork2 = new Fork("Fork 2");

		// Give the diners their fork objects.
		// Diner 1 picks up Fork 1 first, then tries for Fork 2.
		// Diner 2 picks up Fork 2 first, then tries for Fork 1.
		Diner diner1 = new Diner("Diner 1", fork1, fork2);
		Diner diner2 = new Diner("Diner 2", fork2, fork1);

		// Create a separate thread for each diner.
		// Each thread represents a diner acting at the same time.
		Thread thread1 = new Thread(diner1);
		Thread thread2 = new Thread(diner2);

		// start begins each thread's run method.
		thread1.start();
		thread2.start();

		// Simulation:
		// 1. Diner 1 locks Fork 1.
		// 2. Diner 2 locks Fork 2.
		// 3. Diner 1 waits for the locked Fork 2.
		// 4. Diner 2 waits for the locked Fork 1.
		// 5. Neither diner can continue, so the threads are deadlocked.
	}
}