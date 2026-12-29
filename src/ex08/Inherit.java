package ex08;

public class Inherit {
    public static void main(String[] args) {
        Drink[] drinks={
                new Coffee("아메리카노",3000,3,true),
                new Tea("캐모마일",5000,3)
        };
        for (Drink d:drinks){
            System.out.println(d.info()+" : "+d.recipe());
        }
    }
}
