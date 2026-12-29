package Practice.multiThreading;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class MyCallableUsingLambda {
	public static void main(String[] args) throws InterruptedException, ExecutionException {
		ExecutorService e = Executors.newSingleThreadExecutor();
		Future<Integer> res = e.submit(() -> {
			System.out.println("Callable using lambda");
			return 45;
		});
		System.out.println(res.get());
		e.shutdown();
	}

}
