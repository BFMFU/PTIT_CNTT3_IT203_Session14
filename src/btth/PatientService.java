package btth;

import java.util.*;

public class PatientService implements Manageable<Patient> {

	private Set<Patient> patients = new HashSet<>();
	private Map<String, List<MedicalRecord>> recordMap = new HashMap<>();
	private Scanner sc = new Scanner(System.in);

	@Override
	public void add(Patient p) {
		for (Patient patient : patients) {
			if (patient.getId().equalsIgnoreCase(p.getId())) {
				System.out.println("ID đã tồn tại!");
				return;
			}
		}
		patients.add(p);
		System.out.println("Thêm thành công!");
	}

	@Override
	public void update(String id) {
		for (Patient p : patients) {
			if (p.getId().equalsIgnoreCase(id)) {
				System.out.print("Tên mới: ");
				p.setName(sc.nextLine());
				System.out.print("Tuổi mới: ");
				p.setAge(Integer.parseInt(sc.nextLine()));
				System.out.print("SĐT mới: ");
				p.setPhone(sc.nextLine());
				System.out.println("Cập nhật thành công!");
				return;
			}
		}
		System.out.println("Không tìm thấy bệnh nhân!");
	}

	@Override
	public void delete(String id) {
		patients.removeIf(p -> p.getId().equalsIgnoreCase(id));
		recordMap.remove(id);
		System.out.println("Đã xóa!");
	}

	@Override
	public void displayAll() {
		patients.forEach(Patient::displayInfo);
	}

	public void addRecord(String patientId, MedicalRecord record) {
		recordMap.putIfAbsent(patientId, new ArrayList<>());
		recordMap.get(patientId).add(record);
		System.out.println("Thêm hồ sơ thành công!");
	}

	public void viewRecords(String patientId) {
		List<MedicalRecord> list = recordMap.get(patientId);
		if (list == null || list.isEmpty()) {
			System.out.println("Không có hồ sơ.");
			return;
		}
		list.forEach(System.out::println);
	}

	public void deleteRecord(String patientId, String recordId) {
		List<MedicalRecord> list = recordMap.get(patientId);
		if (list != null) {
			list.removeIf(r -> r.getRecordId().equalsIgnoreCase(recordId));
			System.out.println("Đã xóa hồ sơ.");
		}
	}

	public void searchById(String id) {
		patients.stream()
				.filter(p -> p.getId().equalsIgnoreCase(id))
				.forEach(Patient::displayInfo);
	}

	public void searchByName(String keyword) {
		patients.stream()
				.filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()))
				.forEach(Patient::displayInfo);
	}

	public void sortByName() {
		TreeSet<Patient> sorted = new TreeSet<>(patients);
		sorted.forEach(Patient::displayInfo);
	}

	public void sortByAge() {
		List<Patient> list = new ArrayList<>(patients);
		list.sort((a, b) -> Integer.compare(a.getAge(), b.getAge()));
		list.forEach(Patient::displayInfo);
	}

	public void sortById() {
		List<Patient> list = new ArrayList<>(patients);
		list.sort((a, b) -> a.getId().compareToIgnoreCase(b.getId()));
		list.forEach(Patient::displayInfo);
	}
}
