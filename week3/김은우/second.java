
import java.util.Scanner;

public class second {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("=== 등급 판별 프로그램 ===");
    System.out.print("점수를 입력하세요 (0~100): ");


    int score = scanner.nextInt();


    if (score < 0 || score > 100) {
      System.out.println("[오류] 잘못된 입력입니다. 0에서 100 사이의 점수를 입력해주세요.");
    }

    else {
      char grade;

      if (score >= 90) {
        grade = 'A';
      } else if (score >= 80) {
        grade = 'B';
      } else if (score >= 70) {
        grade = 'C';
      } else {
        grade = 'D';
      }

      System.out.println("당신의 점수는 " + score + "점이며, 등급은 '" + grade + "'입니다.");
    }

    scanner.close();
  }
}