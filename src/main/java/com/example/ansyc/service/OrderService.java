package com.example.ansyc.service;

import java.util.Random;
import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class OrderService {
    public static Random random = new Random();

    @Autowired
    private AsyncTask asyncTask;

    public void doShop() {
        try {
            createOrder();
            CompletableFuture<String> pay = asyncTask.pay();
            pay.whenComplete((result,ex) -> {
                if (ex == null) {
                    log.info("支付任务正常结束，支付结果:{}", result);
                } else {
                    log.error("支付任务异常,异常内容为:", ex);
                }
            });
            CompletableFuture<String> vip = asyncTask.vip();
            vip.whenComplete((result, ex) -> {
                if (ex == null) {
                    log.info("vip任务正常结束,结果:{}",result);
                } else {
                    log.error("vip任务异常结束,异常信息为:{}", ex.getMessage(),ex);
                }
            });
            asyncTask.sendSms();
            otherJob();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

    public void createOrder() {
        log.info("下单成功");
    }

    /**
     * 错误使用，由于同一类中互相调用不会使用代理类，因此注解失效
     */
    @Async("taskExecutor")
    public void otherJob() {
        log.info("开始做任务:物流");
        long start = System.currentTimeMillis();
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        long end = System.currentTimeMillis();
        log.info("完成物流任务，耗时:{}毫秒", end - start);
    }
}
