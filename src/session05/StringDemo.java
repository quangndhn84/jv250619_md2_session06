package session05;

public class StringDemo {
    public static void main(String[] args) {
        String str1 = "Rikkei Education";
        String str2 = "Rikkei Education";
        String str3 = new String("Rikkei Education");
        String str4 = new String("Rikkei Education");
        //So sanh bang equal - So sanh gia tri
        System.out.println("So sanh str1 va str2 voi equals: " + str1.equals(str2));//true
        System.out.println("So sanh str1 va str3 voi equals: " + str1.equals(str3));//true
        System.out.println("So sanh str3 va str4 voi equals: " + str3.equals(str4));//true
        //So sanh voi == - So sanh gia tri + dia chi o nho
        System.out.println("So sanh str1 va str2 voi ==: " + (str1 == str2));//true cung tro vao 1 pool -->  cung dia chi nho
        System.out.println("So sanh str1 va str3 voi ==: " + (str1 == str3));//false - 1 heap - 1 pool
        System.out.println("So sanh str3 va str4 voi ==: " + (str3 == str4));//false o 2 dia chi khac nhau
        String str5 = "rikkei eduCATION";
        System.out.println("So sanh voi EQUALS: " + str1.equals(str5));//false
        System.out.println("So sanh voi EQUALINGORECASE: " + str1.equalsIgnoreCase(str5));//true

        String str6 = str5.replace("eduCATION", "Hoc vien");
        System.out.println("Gia tri chuoi str6: " + str6);


    }
}
