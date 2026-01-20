package poolableresource;

public interface Poolable {
	public boolean isBusy();
	public void setBusy(boolean b);
}
