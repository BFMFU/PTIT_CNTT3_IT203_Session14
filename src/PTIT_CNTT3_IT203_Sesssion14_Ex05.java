import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;
class PatientEx05 {
	private String name;
	private int severity;
	private int arrivalTime;

	public PatientEx05(String name, int severity, int arrivalTime) {
		this.name = name;
		this.severity = severity;
		this.arrivalTime = arrivalTime;
	}

	public String getName() {
		return name;
	}

	public int getSeverity() {
		return severity;
	}

	public int getArrivalTime() {
		return arrivalTime;
	}

	@Override
	public String toString() {
		return name + " (Mức " + severity + ", đến lúc " + arrivalTime + ")";
	}
}
public class PTIT_CNTT3_IT203_Sesssion14_Ex05 {
	public static void main(String[] args) {

		Comparator<PatientEx05> priorityComparator = new Comparator<PatientEx05>() {
			@Override
			public int compare(PatientEx05 p1, PatientEx05 p2) {

				if (p1.getSeverity() != p2.getSeverity()) {
					return p1.getSeverity() - p2.getSeverity();
				}

				return p1.getArrivalTime() - p2.getArrivalTime();
			}
		};

		Set<PatientEx05> emergencyQueue = new TreeSet<>(priorityComparator);

		emergencyQueue.add(new PatientEx05("Bệnh nhân A", 3, 800));
		emergencyQueue.add(new PatientEx05("Bệnh nhân B", 1, 815));
		emergencyQueue.add(new PatientEx05("Bệnh nhân C", 1, 805));

		System.out.println("Thứ tự xử lý:");
		for (PatientEx05 p : emergencyQueue) {
			System.out.println(p);
		}
	}
}
