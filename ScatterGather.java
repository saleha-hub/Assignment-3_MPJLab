package mpjlab;

import mpi.*;

public class ScatterGather {
    public static void main(String[] args) throws Exception {
        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        if (size != 4) {
            if (rank == 0) {
                System.err.println("Error: ScatterGather requires exactly 4 processes (-np 4).");
            }
            MPI.Finalize();
            return;
        }
        final int ROOT = 0;
        final int UNIT_SIZE = 4;
        final int TOTAL_SIZE = size * UNIT_SIZE;
        
        int[] sendBuffer = null;
        int[] finalRecvBuffer = null;
        int[] localBuffer = new int[UNIT_SIZE];
        MPI.Finalize();
        
        if (rank == ROOT) {
            sendBuffer = new int[TOTAL_SIZE];
            finalRecvBuffer = new int[TOTAL_SIZE];
            
            if (rank == ROOT) {
                sendBuffer = new int[TOTAL_SIZE];
                finalRecvBuffer = new int[TOTAL_SIZE];
                for (int i = 0; i < TOTAL_SIZE; i++) {
                    sendBuffer[i] = i + 1;
                }
                
                if (rank == ROOT) {
                    sendBuffer = new int[TOTAL_SIZE];
                    finalRecvBuffer = new int[TOTAL_SIZE];
                    for (int i = 0; i < TOTAL_SIZE; i++) {
                        sendBuffer[i] = i + 1;
                    }
                    System.out.print("Root (Rank 0) initial dataset: ");
                    for (int val : sendBuffer) {
                        System.out.print(val + " ");
                    }
                    System.out.println();
                }
                MPI.COMM_WORLD.Scatter(
                        sendBuffer, 0, UNIT_SIZE, MPI.INT,
                        localBuffer, 0, UNIT_SIZE, MPI.INT,
                        ROOT
                    );
            }
            System.out.println("Process " + rank + " received: [" +
                    localBuffer[0] + ", " + localBuffer[1] + ", " +
                    localBuffer[2] + ", " + localBuffer[3] + "]");
            
            for (int i = 0; i < UNIT_SIZE; i++) {
                localBuffer[i] = localBuffer[i] * 2;
            }
            
            System.out.println("Process " + rank + " doubled values: [" +
                    localBuffer[0] + ", " + localBuffer[1] + ", " +
                    localBuffer[2] + ", " + localBuffer[3] + "]");
            
            MPI.COMM_WORLD.Gather(
                    localBuffer, 0, UNIT_SIZE, MPI.INT,
                    finalRecvBuffer, 0, UNIT_SIZE, MPI.INT,
                    ROOT
                );
            
            if (rank == ROOT) {
                System.out.print("Root (Rank 0) final gathered dataset: ");
                for (int val : finalRecvBuffer) {
                    System.out.print(val + " ");
                }
                System.out.println();
            }
        }
    }
}