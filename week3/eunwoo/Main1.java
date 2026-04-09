
import java.util.Scanner;

public class Main1 {
  public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);

    System.out.println("=== 기본 계산 프로그램 ===");

    // 두 개의 정수 입력받기
    System.out.print("첫 번째 정수를 입력하세요: ");
    int num1 = scanner.nextInt();

    System.out.print("두 번째 정수를 입력하세요: ");
    int num2 = scanner.nextInt();

    System.out.println("\n--- 연산 결과 ---");

    // 사칙연산 수행 및 출력
    System.out.println("덧셈: " + num1 + " + " + num2 + " = " + (num1 + num2));
    System.out.println("뺄셈: " + num1 + " - " + num2 + " = " + (num1 - num2));
    System.out.println("곱셈: " + num1 + " * " + num2 + " = " + (num1 * num2));

    // 나눗셈 (정수 나눗셈)

    if (num2 != 0) {
      System.out.println("나눗셈: " + num1 + " / " + num2 + " = " + (num1 / num2));
    } else {
      System.out.println("나눗셈: 0으로 나눌 수 없습니다.");
    }

    scanner.close();
  }
}