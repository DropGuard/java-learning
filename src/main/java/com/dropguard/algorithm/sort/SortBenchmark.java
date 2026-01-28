package com.dropguard.algorithm.sort;

import org.openjdk.jmh.annotations.*;

import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.Random;


@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MICROSECONDS)
// 3. 预热 (Warmup) 跑 3 轮，正式测量 (Measurement) 跑 5 轮
@Warmup(iterations = 3, time = 1)
@Measurement(iterations = 5, time = 1)
// 4. 每个进程跑 1 次 (Fork)
@Fork(1)
// 5. 这是一个状态类 (State)，在这个范围内共享变量
@State(Scope.Thread)
public class SortBenchmark {

    private int[] data;
    private Sorter bubbleSort;
    private Sorter quickSort;
    private Sorter insertionSort;
    private Sorter selectionSort;

    // 每次测试前，准备好数据 (Setup)
    @Setup(Level.Invocation)
    public void setup() {
        // 使用 JDK 17+ / 25 风格的随机数生成
        // 保证每次排序的数据是一样“乱”的，但不计入排序时间
        data = new Random(42).ints(10_000, 0, 10000).toArray();
        bubbleSort = new BubbleSort();
        quickSort = new QuickSort();
        insertionSort = new InsertionSort();
        selectionSort = new SelectionSort();
    }

    @Benchmark
    public void testBubbleSort() {
        bubbleSort.sort(data);
    }

    @Benchmark
    public void testQuickSort() {
        quickSort.sort(data);
    }

    @Benchmark
    public void testInsertionSort() {
        insertionSort.sort(data);
    }

    @Benchmark
    public void testSelectionSort() {
        selectionSort.sort(data);
    }

    @Benchmark
    public void testSTDSort() {
        Arrays.sort(data);
    }
}