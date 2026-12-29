package Practice.multiThreading;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CheckExecuteMethod {
	public static void main(String[] args) throws InterruptedException, ExecutionException {
		ExecutorService e = Executors.newSingleThreadExecutor();

		// MyRunnable.run() returns void, so we cannot store a call to run() directly.
		// However, submit(Runnable) itself has a return type of Future<?>—it wraps the
		// Runnable
		// inside a FutureTask (via Executors.callable(runnable, null)) and returns that
		// tracking reference.
		Future<?> f = e.submit(new MyRunnable());

		// Prints the FutureTask object reference and its completion state
		System.out.println(f);

		// Waits for run() to finish, then returns null because Runnable produces no
		// result
		System.out.println(f.get());

		// Note: e.execute(new MyRunnable()) has a void return type, so it cannot be
		// assigned to a variable
		e.shutdown();
	}

}