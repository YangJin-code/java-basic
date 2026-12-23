public class Variables {
    public static void main(String[] args) {
        String name="아메리카노";
        name="카푸치노";
        char size='S';
        size='L';
        int price =4500;
        double rating=4.7;
        long totalSales=3_000_000_000L;
        boolean iced=true;
        var shop="루나 카페";
        final int TAX_RATE=10;

//        System.out.println(shop+" / "+name+" size: "+size+", ice?"+iced);
//        System.out.println("가격: "+price+"원");
//        System.out.println("평점: "+rating);
//        System.out.println("누적매출: "+totalSales);



        // 7 나누기 2 (정수끼리) 출력
// 7 나누기 2.0 (한쪽이 소수) 출력

// 가격의 반값을 변수에 담고 출력
// 세금 출력 (곱하기 먼저, 나누기 나중)
//        System.out.println(7 / 2);
//        System.out.println(7 / 2.0);
//
//        int half = price / 2;
//        System.out.println("반값 " + half);
//        System.out.println("세금 " + price * TAX_RATE / 100 + "원");


        // int → double 자동 변환
// double → int 직접 변환 (소수점 버림)
// 두 값 출력

// 문자열 "3000" → 숫자
// 가격(숫자) → 문자열

// 숫자 + 1000 출력
// 문자열 + 1000 출력
        double d = price;
        int back= (int) 4.99;
        System.out.println(d+ " "+back);

        int fromText=Integer.parseInt("3000");
        System.out.println(fromText);
        String toText=String.valueOf(price);
        System.out.println(toText + 1000);

    }
}
