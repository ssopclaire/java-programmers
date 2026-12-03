package lv1;

import java.util.Arrays;

public class MemoryScore {
    public int[] solution(String[] name, int[] yearning, String[][] photo) {
        int[] answer = new int[photo.length];

        return answer;
    }

    public static void main(String[] args) {
        MemoryScore solver = new MemoryScore();

        System.out.println(Arrays.toString(solver.solution(
                new String[]{"may", "kein", "kain", "radi"},
                new int[]{5, 10, 1, 3},
                new String[][]{
                        {"may", "kein", "kain", "radi"},
                        {"may", "kein", "brin", "deny"},
                        {"kon", "kain", "may", "coni"}
                }
        )));

        System.out.println(Arrays.toString(solver.solution(
                new String[]{"kali", "mari", "don"},
                new int[]{11, 1, 55},
                new String[][]{
                        {"kali", "mari", "don"},
                        {"pony", "tom", "teddy"},
                        {"con", "mona", "don"}
                }
        )));
    }
}