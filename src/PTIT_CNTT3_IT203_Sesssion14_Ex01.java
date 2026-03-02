import java.util.*;
public class PTIT_CNTT3_IT203_Sesssion14_Ex01 {
	public static void main(String[] args) {

		List<String> input = Arrays.asList(
				"Nguyễn Văn A – Yên Bái",
				"Trần Thị B – Thái Bình",
				"Nguyễn Văn A – Yên Bái",
				"Lê Văn C – Hưng Yên"
		);


		Set<String> patients = new LinkedHashSet<>(input);

		System.out.println("Danh sách gọi khám:");
		for (String name : patients) {
			System.out.println(name);
		}
	}
}
