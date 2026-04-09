import java.util.Scanner;

public class third {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);


    System.out.print("학생 수를 입력하세요: ");
    int studentCount = scanner.nextInt();


    int[] scores = new int[studentCount];
    int sum = 0;


    for (int i = 0; i < studentCount; i++) {
      System.out.print((i + 1) + "번 학생의 점수를 입력하세요: ");
      scores[i] = scanner.nextInt();
      sum += scores[i];
    }


    double average = (double) sum / studentCount;

    // 5. 결과 출력
    System.out.println("\n--- 최종 결과 ---");
    System.out.println("입력된 학생 수: " + studentCount + "명");
    System.out.printf("전체 평균: %.2f점\n", average);

    scanner.close();
  }
}