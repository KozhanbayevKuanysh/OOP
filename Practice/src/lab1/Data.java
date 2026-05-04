package lab1;

public class Data {
	
	private double sum;
	private double max;
	private int count;
	
	public Data() {
//		this.sum = 0;
		this.max = -999999999;
//		this.count = 0;
	}
	
	public void add(double val) {
		sum += val;
		count++;
		if (count == 1 || val > max) {
			max = val;
		}
	}
	public double avg() {
		if(count == 0) return 0;
		return sum / count;
	}
	
	public double maximu() {
		if(count == 0) return 0;
		return max;
	}
	public static void main(String[] args) {
		
	}
	
}
