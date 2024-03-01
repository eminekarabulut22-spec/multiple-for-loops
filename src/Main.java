public class Main {

        public static void main(String[] args) {

            LOOP_A: for (int i = 0; i < 10; i++) {
                System.out.println("i->"+i);

                LOOP_B:for (int j = 0; j < 10; j++) {
                    System.out.println("j->"+j);
                    if (i==5 && j== 5){
                        System.out.println("Çıkış");
                        break LOOP_A;
                    }
                    System.out.println("j-<"+j);
                }
                System.out.println("i-<"+i);
            }

            System.out.println("Hello world!");

        }
    }
