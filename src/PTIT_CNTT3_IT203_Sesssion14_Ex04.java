import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
public class PTIT_CNTT3_IT203_Sesssion14_Ex04 {
	public static void main(String[] args) {

		List<String> diseaseList = new ArrayList<>();
		diseaseList.add("Cúm A");
		diseaseList.add("Sốt xuất huyết");
		diseaseList.add("Cúm A");
		diseaseList.add("Covid-19");
		diseaseList.add("Cúm A");
		diseaseList.add("Sốt xuất huyết");

		Map<String, Integer> statistics = new TreeMap<>();

		for (String disease : diseaseList) {
			if (statistics.containsKey(disease)) {
				statistics.put(disease, statistics.get(disease) + 1);
			} else {
				statistics.put(disease, 1);
			}
		}

		System.out.println("BÁO CÁO CA BỆNH TRONG NGÀY:");
		for (Map.Entry<String, Integer> entry : statistics.entrySet()) {
			System.out.println(entry.getKey() + ": " + entry.getValue() + " ca");
		}
	}
}