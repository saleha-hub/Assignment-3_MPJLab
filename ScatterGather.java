package mpjlab;

import mpi.*;

public class ScatterGather {
    public static void main(String[] args) throws Exception {
        MPI.Init(args);

        MPI.Finalize();
    }
}