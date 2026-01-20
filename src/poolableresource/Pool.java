package poolableresource;
import java.util.ArrayList;
import java.util.List;

public class Pool {
	private List<Poolable> pool = new ArrayList<Poolable>();
	private int poolSize = 5;
	
	public Pool(int size) {
		poolSize = size;
		// Eager initialisation
		for(int i=0; i<poolSize; ++i) {
			pool.add(new Resource(i));
		}
	}
	
	public Poolable getResource() {
		for(Poolable p: pool) {
			if (!p.isBusy()) {
				return p;
			}
		}
		return null;
	}
}
