import java.util.Scanner;

public class RockPaperScissors {
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in, "MS949");
        String str[] = {"가위", "바위", "보"};   // 참고사항 (1)

        System.out.println("컴퓨터와 가위 바위 보 게임을 시작합니다.");

        while (true) {
            System.out.print("가위 바위 보!>> ");
            String user = scanner.nextLine().trim();

            // quit 입력 시 종료
            if (user.equals("quit")) {
                System.out.println("게임을 종료합니다 ...");
                break;
            }

            // 잘못된 입력 처리
            if (!user.equals("가위") && !user.equals("바위") && !user.equals("보")) {
                System.out.println("잘못 입력했습니다. 가위, 바위, 보 중에서 입력하세요.");
                System.out.println("------------------------------------------------------");
                continue;
            }

            int n = (int)(Math.random() * 3);   // 참고사항 (2)
            String result;

            if (user.equals(str[n])) {           // 참고사항 (3)
                result = "비겼습니다.";
            } else if ((user.equals("가위") && str[n].equals("보"))
                    || (user.equals("바위") && str[n].equals("가위"))
                    || (user.equals("보") && str[n].equals("바위"))) {
                result = "사용자가 이겼습니다.";
            } else {
                result = "컴퓨터가 이겼습니다.";
            }

            System.out.println("사용자=" + user + ", 컴퓨터=" + str[n] + " -> " + result);
            System.out.println("------------------------------------------------------");
        }
        scanner.close();
    }
}
