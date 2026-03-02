import java.util.*;
class Patient {
	private String name;
	private int age;
	private String department;

	public Patient(String name, int age, String department) {
		this.name = name;
		this.age = age;
		this.department = department;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getDepartment() {
		return department;
	}

	@Override
	public String toString() {
		return "Patient(" + name + ")";
	}
}
public class PTIT_CNTT3_IT203_Sesssion14_Ex06 {
	public static void main(String[] args) {

		List<Patient> patientList = new ArrayList<>();
		patientList.add(new Patient("Lan", 30, "Tim mạch"));
		patientList.add(new Patient("Hùng", 45, "Nội tiết"));
		patientList.add(new Patient("Mai", 28, "Tim mạch"));

		Map<String, List<Patient>> departmentMap = new HashMap<>();

		for (Patient p : patientList) {

			String dept = p.getDepartment();

			if (!departmentMap.containsKey(dept)) {
				departmentMap.put(dept, new ArrayList<>());
			}

			departmentMap.get(dept).add(p);
		}

		for (Map.Entry<String, List<Patient>> entry : departmentMap.entrySet()) {
			System.out.println("Key \"" + entry.getKey() + "\" -> Value " + entry.getValue());
		}

		String maxDepartment = "";
		int maxCount = 0;

		for (Map.Entry<String, List<Patient>> entry : departmentMap.entrySet()) {
			int size = entry.getValue().size();

			if (size > maxCount) {
				maxCount = size;
				maxDepartment = entry.getKey();
			}
		}

		System.out.println("\nKhoa " + maxDepartment + " đang đông nhất ("
				                   + maxCount + " bệnh nhân)");
	}
}
