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
        System.out.println(shop+" / "+name+" size: "+size+", ice?"+iced);
        System.out.println("가격: "+price+"원");
        System.out.println("평점: "+rating);
        System.out.println("누적매출: "+totalSales);
    }
}
