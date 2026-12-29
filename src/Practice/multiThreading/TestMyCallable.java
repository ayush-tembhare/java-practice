package Practice.multiThreading;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class TestMyCallable {
	public static void main(String[] args) throws InterruptedException, ExecutionException {
		ExecutorService e = Executors.newSingleThreadExecutor();
		Future<Integer> minVal = e.submit(new MyCallable());
		System.out.println(minVal.get());
		e.shutdown();
	}

}
