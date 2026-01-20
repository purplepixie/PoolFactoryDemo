package application;

import poolableresource.Pool;
import poolableresource.Resource;

public class Main {

	public static void main(String[] args) {
		//Resource r = new Resource(); - protected so won't work outside of package
		
		Pool pool = new Pool(3);

		int iterations = 5;
		
		for (int i=0; i<iterations; ++i)
		{
			Resource r = (Resource) pool.getResource();
			if (r != null) {
				r.doSomething();
			}
		}
		
		for (int i=0; i<iterations; ++i)
		{
			Resource r = (Resource) pool.getResource();
			if (r != null) {
				r.setBusy(true);
				r.doSomething();
			}
			else
				System.out.println("No free resource available");
		}
	}

}
