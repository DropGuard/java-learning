package com.dropguard.algorithm.sort; // 你的包名

import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;

public class Main {
    static void main() throws RunnerException {
        // 1. 配置 JMH 运行参数
        Options opt = new OptionsBuilder()
                // 关键点：这里填你的 Benchmark 类的名字
                // 如果你的测试类叫 SortBenchmark，就填 SortBenchmark.class.getSimpleName()
                .include(SortBenchmark.class.getSimpleName())
                .forks(1) // 只启动一个进程，方便观察
                .build();

        // 2. 启动引擎！
        // 这行代码执行后，JMH 就会接管控制权，去寻找所有打上 @Benchmark 标签的方法
        new Runner(opt).run();
    }
}