package com.wealth.common.job;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

class KarthiJobConfigTest {

	@Test
	void thePoolUsesTheGivenSizesAndIdleThreadsExpire() {
		ThreadPoolTaskExecutor pool = new KarthiJobConfig().threadPoolTaskExecutor(2, 4, 8);
		try {
			assertEquals(2, pool.getCorePoolSize());
			assertEquals(4, pool.getMaxPoolSize());
			assertEquals(60, pool.getKeepAliveSeconds());
			assertTrue(pool.getThreadPoolExecutor().allowsCoreThreadTimeOut());
			assertEquals(8, pool.getThreadPoolExecutor().getQueue().remainingCapacity());
		} finally {
			pool.shutdown();
		}
	}

	@Test
	void aMaxBelowTheCoreIsRaisedToTheCoreSoThePoolStaysValid() {
		ThreadPoolTaskExecutor pool = new KarthiJobConfig().threadPoolTaskExecutor(3, 1, 5);
		try {
			assertEquals(3, pool.getMaxPoolSize());
		} finally {
			pool.shutdown();
		}
	}
}
