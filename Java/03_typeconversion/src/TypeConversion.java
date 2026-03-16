public class TypeConversion {
    public static void main(String[] args) {
        byte b = 127; // byte는 127 ~ -128까지 저장 가능.
        int i = 100;

        System.out.println(b+i); // 227
        System.out.println(10 / 4); // 2
        System.out.println(10.0 / 4); // 2.5
        System.out.println((char)0x12340041); // A (0x12340041 -> 0x0041)
        System.out.println((byte)(b+i)); // -29 (byte)227 -> 11100011 -> 음수 이므로 2의 보수: 00011101 -> -29
        System.out.println((int)2.9 + 1.8); // 3.8
        System.out.println((int)(2.9 + 1.8)); // 4
        System.out.println((int)2.9 + (int)1.8); // 3
    }
}
