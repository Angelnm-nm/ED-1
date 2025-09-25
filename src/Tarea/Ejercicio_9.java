package Tarea;

public class Ejercicio_9
{
    static void main(String[] args) {
     int A = 1;
     int B = 2;
     int C = 3;
     int D = 4;

        System.out.println("A =" + A + "B =" + B + "C =" + C + "D =" + D);
        int variable = A;
        int variable2 = B;

        A = D;
        B = C;
        C = variable;
        D = variable2;

        System.out.println("A=" + A + " B=" + B + " C=" + C + " D=" + D);


    }
}
