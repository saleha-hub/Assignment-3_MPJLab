package mpjlab;

import mpi.*;

public class PingPong {
    public static void main(String[] args) throws Exception {
        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        if (size < 2) {
            if (rank == 0) {
                System.err.println("Error: Ping-Pong requires at least 2 processes (-np 2).");
            }
            MPI.Finalize();
            return;
        }

        final int LIMIT = 10;
        final int TAG = 0;
        int[] counter = new int[1];

        if (rank == 0) {
            counter[0] = 0;
            System.out.println("Process 0 initialized counter = " + counter[0]);

            while (counter[0] < LIMIT) {
                MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, 1, TAG);
                System.out.println("Process 0 sent counter = " + counter[0] + " to Process 1");

                MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, 1, TAG);
                System.out.println("Process 0 received counter = " + counter[0] + " from Process 1");
            }
            System.out.println("Threshold (" + LIMIT + ") reached. Process 0 terminating cleanly.");

        } else if (rank == 1) {
            while (true) {
                MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, 0, TAG);
                System.out.println("Process 1 received counter = " + counter[0] + " from Process 0");

                counter[0]++;

                MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, 0, TAG);
                System.out.println("Process 1 incremented & sent counter = " + counter[0] + " to Process 0");

                if (counter[0] >= LIMIT) {
                    break;
                }
            }
            System.out.println("Threshold (" + LIMIT + ") reached. Process 1 terminating cleanly.");
        }

        MPI.Finalize();
    }
}