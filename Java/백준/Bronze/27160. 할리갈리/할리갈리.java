import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Main {

	public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	public static StringBuilder sb = new StringBuilder();
	public static StringTokenizer st;

	public static int n;
	public static Map<String, Integer> map = new HashMap<>();

	public static void main(String[] args) throws IOException {
		init();
		solve();
	}

	public static void init() throws IOException {
		n = Integer.parseInt(br.readLine());
		for (int i = 0; i < n; i++) {
			st = new StringTokenizer(br.readLine());
			String fruit = st.nextToken();
			int count = Integer.parseInt(st.nextToken());
			if (map.containsKey(fruit)) {
				map.put(fruit, map.get(fruit) + count);
			} else {
				map.put(fruit, count);
			}
		}
	}

	public static void solve() {
		boolean flag = false;
		for (Map.Entry<String, Integer> entry : map.entrySet()) {
			if (entry.getValue() == 5) {
				flag = true;
				break;
			}
		}

		System.out.print(flag ? "YES" : "NO");
	}
}
