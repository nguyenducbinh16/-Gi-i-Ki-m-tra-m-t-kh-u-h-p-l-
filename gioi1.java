import java.util.Scanner;

public class gioi1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("nhap mat khau:");
        String matkhau = sc.nextLine();
        String regex = "^(?=.+[a-z])(?=.*[A-Z])(?=.\\d)(?=.*[@#$!%]).{8,}$";
        if (matkhau.matches(regex)) {
            System.out.println("mat khau hop le:");
        }else {
            System.out.println(" mat khau hop le:");
        }
    }
}
