package Practice.multiThreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class UseOfThreadPool {
	public static void main(String[] args) {
		// Creates a thread pool with a fixed set of 3 reusable worker threads
		ExecutorService e = Executors.newFixedThreadPool(3);

		for (int i = 0; i < 20; i++) {
			// Effectively final copy of 'i' required so it can be safely captured inside
			// the lambda
			int customerId = i;

			// Submits 20 tasks to the queue; the 3 pool threads pick up and reuse them
			// concurrently
			// Execution order is non-deterministic because the OS thread scheduler manages
			// thread timing
			e.execute(() -> {
				System.out.println("Transaction for customer " + customerId + " is processed by "
						+ Thread.currentThread().getName());
			});
		}

		// Stops accepting new tasks and shuts down the pool once all queued tasks
		// finish
		e.shutdown();
	}

}