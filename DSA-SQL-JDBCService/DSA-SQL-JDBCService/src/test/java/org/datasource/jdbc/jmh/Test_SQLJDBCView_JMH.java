package org.datasource.jdbc.jmh;

import org.datasource.jdbc.views.teams.TeamsViewBuilder;
import org.openjdk.jmh.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.concurrent.TimeUnit;

@SpringBootTest
@State(Scope.Benchmark)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MICROSECONDS)
public class Test_SQLJDBCView_JMH extends AbstractBenchmark {

    @Autowired
    private TeamsViewBuilder teamsViewBuilder;

    @Benchmark
    public void test_TeamsView() throws Exception {
        System.out.println("teamsViewBuilder is null? " + teamsViewBuilder);
        teamsViewBuilder.build().getViewList();
    }
}