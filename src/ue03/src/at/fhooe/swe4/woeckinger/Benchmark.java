package at.fhooe.swe4.woeckinger;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalTime;
import java.util.*;


public class Benchmark {
    public static void heapVsDHeapBenchmark() {
        List<Integer> noOfElements = new ArrayList<>();
        for (int i = 0; i < 15; i ++) {
            noOfElements.add((int) (100 * Math.pow(2, i)));
        }
        //crewte outFile
        File enqueueTestFile = new File("doc/enq_HeapVsDHeap.csv");
        File dequeueTestFile = new File("doc/deq_HeapVsDHeap.csv" );

        for (Integer noOfElement : noOfElements) {
            System.out.println("Start enqueue test for " + noOfElement + " at " + LocalTime.now());
            //Create Heap
            PQueue<Integer> heap = new Heap<>();
            //Create DHeap
            PQueue<Integer> dHeap = new DHeap<>(2);
            //Create random numbers
            List<Integer> randomNumbers = new ArrayList<>();
            Random rand = new Random();
            for (int j = 0; j < noOfElement; j++) {
                randomNumbers.add(rand.nextInt());
            }
            //Start time for Heap
            long startTimeHeap = System.nanoTime();
            for (Integer number : randomNumbers) {
                heap.enqueue(number);
            }
            //End time for Heap
            long endTimeHeap = System.nanoTime();
            //Start time for DHeap
            long startTimeDHeap = System.nanoTime();
            for (Integer number : randomNumbers) {
                dHeap.enqueue(number);
            }
            //End time for DHeap
            long endTimeDHeap = System.nanoTime();

            //dequeue
            System.out.println("Start dequeue test for " + noOfElement + " at " + LocalTime.now());
            //Start time for Heap
            long startTimeHeapDeq = System.nanoTime();
            while (!heap.isEmpty()) {
                heap.dequeue();
            }
            //End time for Heap
            long endTimeHeapDeq = System.nanoTime();
            //Start time for DHeap
            long startTimeDHeapDeq = System.nanoTime();
            while (!dHeap.isEmpty()) {
                dHeap.dequeue();
            }
            //End time for DHeap
            long endTimeDHeapDeq = System.nanoTime();
            //write to file
            try (FileWriter writer = new FileWriter(enqueueTestFile, true)) {
                writer.write(noOfElement + ";" + (endTimeHeap - startTimeHeap)
                        + ";" + (endTimeDHeap - startTimeDHeap) + "\n");
            } catch (IOException e) {
                System.out.println("Error writing to file: " + e.getMessage());
            }
            try (FileWriter writer = new FileWriter(dequeueTestFile, true)) {
                writer.write(noOfElement + ";" + (endTimeHeapDeq - startTimeHeapDeq)
                        + ";" + (endTimeDHeapDeq - startTimeDHeapDeq) + "\n");
            } catch (IOException e) {
                System.out.println("Error writing to file: " + e.getMessage());
            }
        }



    }

    public static void benchmarkDHeapByD() {
        List<Integer> noOfElements = new ArrayList<>();
        for (int i = 0; i < 15; i++) {
            noOfElements.add((int) (100 * Math.pow(2, i)));
        }

        int[] dValues = {2, 4, 8, 16, 32, 64, 128};

        File enqueueOut = new File("doc/enq_DHeapByD.csv");
        File dequeueOut = new File("doc/deq_DHeapByD.csv");

        try (FileWriter enqWriter = new FileWriter(enqueueOut);
             FileWriter deqWriter = new FileWriter(dequeueOut)) {


            enqWriter.write("n;");
            deqWriter.write("n;");
            for (int d : dValues) {
                enqWriter.write(d + ";");
                deqWriter.write(d + ";");
            }
            enqWriter.write("\n");
            deqWriter.write("\n");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        for (int n : noOfElements) {
            StringBuilder enqLine = new StringBuilder(n);
            StringBuilder deqLine = new StringBuilder(n);
            enqLine.append(n);
            deqLine.append(n);

                System.out.println("Benchmark DHeap with "  + n + " elements at " + LocalTime.now());
            for (int d : dValues) {

                PQueue<Integer> dHeap = new DHeap<>(d);
                List<Integer> numbers = new ArrayList<>();
                Random rand = new Random();
                for (int i = 0; i < n; i++) {
                    numbers.add(rand.nextInt());
                }

                // enqueue()
                long startEnq = System.nanoTime();
                for (Integer number : numbers) {
                    dHeap.enqueue(number);
                }
                long endEnq = System.nanoTime();
                enqLine.append(";").append(endEnq - startEnq);

                // dequeue()
                long startDeq = System.nanoTime();
                while (!dHeap.isEmpty()) {
                    dHeap.dequeue();
                }
                long endDeq = System.nanoTime();
                deqLine.append(";").append(endDeq - startDeq);
            }

            //new line
            try (FileWriter enqWriter = new FileWriter(enqueueOut, true);
                 FileWriter deqWriter = new FileWriter(dequeueOut, true)) {
                enqWriter.write(enqLine + "\n");
                deqWriter.write(deqLine + "\n");
            } catch (IOException e) {
                System.out.println("Error writing result: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Start HeapVsDHeapBenchmark at " + LocalTime.now());
        heapVsDHeapBenchmark();
        System.out.println("End CompareBenchmark at " + LocalTime.now());

        System.out.println("Start DHeapByDBenchmark at " + LocalTime.now());
        benchmarkDHeapByD();
        System.out.println("End DHeapByDBenchmark at " + LocalTime.now());
        System.out.println("Finished all benchmarks at " + LocalTime.now());

    }
}
