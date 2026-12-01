package mpjlab;

import mpi.*;

public class DebugTest {
    public static void main(String[] args) throws Exception {
        MPI.Init(args);
        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        System.out.println("Hello from parallel process " + rank 
        		+ " of " + size);
        MPI.Finalize();
    }
}