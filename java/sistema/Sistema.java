package sistema;

public class Sistema {
public static void main(String[] args) {
System.out.println(proc(5));
}
public static int proc(int k) {
if (k > 0) return proc(k - 2) + proc(k - 1);
return 1;
}
}


