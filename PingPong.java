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

        MPI.Finalize();
    }
}