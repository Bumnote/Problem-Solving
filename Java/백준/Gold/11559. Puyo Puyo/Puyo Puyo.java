import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;

public class Main {

	public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	public static StringBuilder sb = new StringBuilder();
	public static StringTokenizer st;

	public static final int ROW = 6, COL = 12;
	public static final int[] dy = {-1, 1, 0, 0}, dx = {0, 0, -1, 1};
	public static Set<String> set = new HashSet<>(Arrays.asList("R", "G", "B", "P", "Y"));
	public static String[][] map = new String[COL][ROW];

	public static void main(String[] args) throws IOException {
		init();
		solve();
	}

	public static void init() throws IOException {
		for (int i = 0; i < COL; i++) {
			String line = br.readLine();
			for (int j = 0; j < ROW; j++) {
				map[i][j] = String.valueOf(line.charAt(j));
			}
		}
		br.close();
	}

	public static void solve() {
		int cnt = 0;
		while (simulation()) {
			down();
			cnt++;
		}
		System.out.print(cnt);
	}

	public static boolean simulation() {

		boolean isBoom = false;
		boolean[][] visited = new boolean[COL][ROW];

		for (int y = 0; y < COL; y++) {
			for (int x = 0; x < ROW; x++) {
				if (!visited[y][x] && set.contains(map[y][x])) {
					int bombCnt = search(y, x);
					if (bombCnt >= 4) {
						isBoom = true;
						bomb(y, x, visited);
					}
				}
			}
		}

		return isBoom;
	}

	public static int search(int y, int x) {
		String color = map[y][x];
		boolean[][] visited = new boolean[COL][ROW];
		visited[y][x] = true;
		int cnt = 1;

		Queue<int[]> dq = new ArrayDeque<>();
		dq.offer(new int[] {y, x});

		while (!dq.isEmpty()) {

			int[] curr = dq.poll();
			for (int i = 0; i < 4; i++) {
				int nxtY = curr[0] + dy[i];
				int nxtX = curr[1] + dx[i];
				if (inRange(nxtY, nxtX) && !visited[nxtY][nxtX] && map[nxtY][nxtX].equals(color)) {
					visited[nxtY][nxtX] = true;
					cnt++;
					dq.offer(new int[] {nxtY, nxtX});
				}
			}
		}

		return cnt;
	}

	public static void bomb(int y, int x, boolean[][] visited) {

		String color = map[y][x];
		map[y][x] = ".";
		visited[y][x] = true;
		Queue<int[]> dq = new ArrayDeque<>();
		dq.offer(new int[] {y, x});

		while (!dq.isEmpty()) {
			int[] curr = dq.poll();
			for (int i = 0; i < 4; i++) {
				int nxtY = curr[0] + dy[i];
				int nxtX = curr[1] + dx[i];
				if (inRange(nxtY, nxtX) && !visited[nxtY][nxtX] && map[nxtY][nxtX].equals(color)) {
					visited[nxtY][nxtX] = true;
					map[nxtY][nxtX] = ".";
					dq.offer(new int[] {nxtY, nxtX});
				}
			}
		}
	}

	public static void down() {
		for (int y = COL - 1; y >= 1; y--) {
			for (int x = 0; x < ROW; x++) {
				if (map[y][x].equals(".")) {
					for (int ny = y - 1; ny >= 0; ny--) {
						if (!map[ny][x].equals(".")) {
							map[y][x] = map[ny][x];
							map[ny][x] = ".";
							break;
						}
					}
				}
			}
		}
	}

	public static boolean inRange(int y, int x) {
		return 0 <= y && y < COL && 0 <= x && x < ROW;
	}
}
