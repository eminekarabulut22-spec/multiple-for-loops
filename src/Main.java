g

public class Main {
    public static void main(String[] args) {


        boolean stop = false;
        for (int i = 0; (i < 10) && !stop; i++)
        {
            for (int j = 0; (j < 10) && !stop; j++)
            {
                if (i==5 && j== 5)
                    stop = true;
                System.out.println("j-<" + j);
            }
            System.out.println("i-<" + i);
        }
        System.out.println("Hello world!");
    }





}
