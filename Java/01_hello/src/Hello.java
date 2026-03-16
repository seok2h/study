public class Hello {
    public static int sum(int n, int m) {
        return n + m;
    }

    public static void main(String[] args) {
        int i = 20;
        int s;
        char a;

        s = sum(i, 10);
        a = '?';
        System.out.println(a);
        System.out.println("Hello");
        System.out.println(s);

        System.out.println(2 + "안녕");
    }
}

// 파일 명과 클래스 명은 동일해야 합니다.
// 메인이 있는 메소드는 public을 붙여야 한다.