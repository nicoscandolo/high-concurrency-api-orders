package com.nicoscandolo.orders.service.concurrency;

import com.nicoscandolo.orders.domain.Order;
import com.nicoscandolo.orders.domain.OrderStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;

import java.util.concurrent.ThreadLocalRandom;

@Slf4j
@Service
public class OrderProcessorService {

    @Autowired
    private ThreadPoolTaskExecutor orderExecutor;

    public void processOrder(Order order) {
        orderExecutor.execute(() -> {
            try {
                log.info("Processing order {} on {}", order.getId(), Thread.currentThread().getName());
                Thread.sleep(ThreadLocalRandom.current().nextInt(500, 1500));
                order.setStatus(OrderStatus.COMPLETED);
                log.info("Order {} completed", order.getId());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                order.setStatus(OrderStatus.FAILED);
                log.error("Order {} failed", order.getId());
            }
        });
    }

    public int getActiveThreads() {
        return orderExecutor.getActiveCount();
    }

    public int getQueueSize() {
        return orderExecutor.getThreadPoolExecutor().getQueue().size();
    }
}
