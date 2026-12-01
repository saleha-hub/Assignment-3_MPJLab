package mpjlab;

import mpi.*;

public class ScatterGather {
    public static void main(String[] args) throws Exception {
        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        MPI.Finalize();
    }
}