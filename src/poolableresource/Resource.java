package poolableresource;

public class Resource implements Poolable {

	private boolean busy = false;
	private int id = -1;
	
	public boolean isBusy() { return busy; }
	public void setBusy(boolean b) { busy = b; }
	
	public int getID() { return id; }
	
	public void doSomething() {
		System.out.println("Resource #"+id+" is doing something!");
	}
	
	protected Resource(int newid) {
		id = newid;
		System.out.println("New Resource Created #"+newid);
	}
}
