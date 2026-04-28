package com.example.ansyc.service;

import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

/**
 * 异步任务服务类
 */
@Component
@Slf4j
public class AsyncTask {
    private final Executor taskExecutor;
    public static Random random = new Random();

    AsyncTask(Executor taskExecutor) {
        this.taskExecutor = taskExecutor;
    }

    @Async("taskExecutor")
    public void sendSms() throws InterruptedException {
        log.info("开始做任务1：发送短信");
        long start = System.currentTimeMillis();
        Thread.sleep(random.nextInt(10000));
        long end = System.currentTimeMillis();
        log.info("完成任务1，耗时:{}毫秒", end - start);
    }

    @Async("taskExecutor")
    public CompletableFuture<String> pay() throws InterruptedException {
        log.info("开始做任务2：支付");
        long start = System.currentTimeMillis();
        Thread.sleep(random.nextInt(10000));
        long end = System.currentTimeMillis();
        log.info("完成任务2，耗时:{}毫秒", end - start);
        return CompletableFuture.completedFuture("支付完成");
    }

    /**
     * 带返回值的异步调用
     * @return 
     * @throws InterruptedException
     */
    @Async("taskExecutor")
    public CompletableFuture<String> vip() throws InterruptedException {
        log.info("开始做任务3：支付");
        long start = System.currentTimeMillis();
        Thread.sleep(random.nextInt(10000));
        long end = System.currentTimeMillis();
        log.info("完成任务3，耗时:{}毫秒", end - start);
        return CompletableFuture.completedFuture("vip服务已完成");
    }
}
