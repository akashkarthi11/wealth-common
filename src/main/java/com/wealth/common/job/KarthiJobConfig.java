package com.wealth.common.job;


import java.time.ZoneId;

import org.springframework.batch.core.configuration.JobRegistry;
import org.springframework.batch.core.configuration.ListableJobLocator;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.support.MapJobRegistry;
import org.springframework.batch.core.explore.JobExplorer;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.batch.core.launch.support.SimpleJobOperator;
import org.springframework.batch.core.launch.support.TaskExecutorJobLauncher;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.support.transaction.ResourcelessTransactionManager;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.task.TaskExecutor;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@ComponentScan({"com.wealth.common.job"})
@EnableBatchProcessing
@EnableTransactionManagement
public class KarthiJobConfig {

	  @Bean
	  @Primary
	  public PlatformTransactionManager transactionManager() {
	    return new ResourcelessTransactionManager();
	  }
	  
	  @Bean
	  public JobOperator jobOperator(JobRegistry jobRegistry, JobRepository jobRepository, JobLauncher jobLauncher, JobExplorer jobExplorer) {
	    SimpleJobOperator jobOperator = new SimpleJobOperator();
	    jobOperator.setJobExplorer(jobExplorer);
	    jobOperator.setJobLauncher(jobLauncher);
	    jobOperator.setJobRegistry((ListableJobLocator)jobRegistry);
	    jobOperator.setJobRepository(jobRepository);
	    return (JobOperator)jobOperator;
	  }
	  
	  @Bean
	  public ThreadPoolTaskExecutor threadPoolTaskExecutor(@Value("${karthi.job.pool.core:150}") int core, @Value("${karthi.job.pool.max:300}") int max,
			  @Value("${karthi.job.pool.queue:300}") int queue) {
		    ThreadPoolTaskExecutor threadPoolTaskExecutor = new ThreadPoolTaskExecutor();
		    threadPoolTaskExecutor.setCorePoolSize(core);
		    threadPoolTaskExecutor.setMaxPoolSize(Math.max(core, max));
		    threadPoolTaskExecutor.setQueueCapacity(queue);
		    // Idle threads end after a minute, so the pool does not keep its core size once the runs are done.
		    threadPoolTaskExecutor.setAllowCoreThreadTimeOut(true);
		    threadPoolTaskExecutor.setKeepAliveSeconds(60);
		    threadPoolTaskExecutor.setThreadNamePrefix("karthi-job-");
		    threadPoolTaskExecutor.setWaitForTasksToCompleteOnShutdown(true);
		    threadPoolTaskExecutor.setAwaitTerminationSeconds(30);
		    threadPoolTaskExecutor.initialize();
	    return threadPoolTaskExecutor;
	  }
	  
	  @Bean
	  public JobLauncher jobLauncher(JobRepository jobRepository, ThreadPoolTaskExecutor threadPoolTaskExecutor) throws Exception {
	    TaskExecutorJobLauncher jobLauncher = new TaskExecutorJobLauncher();
	    jobLauncher.setJobRepository(jobRepository);
	    jobLauncher.setTaskExecutor((TaskExecutor)threadPoolTaskExecutor);
	    jobLauncher.afterPropertiesSet();
	    return (JobLauncher)jobLauncher;
	  }
	  
	  @Bean
	  public JobRegistry jobRegistry() {
	    return (JobRegistry)new MapJobRegistry();
	  }
	  
	  @Bean
	  public JobExplorer jobExplorer() {
	    return new KarthiJobExplorer();
	  }
	  
	  @Bean
	  public JobRepository jobRepository(@Value("${karthi.time-zone:Asia/Kolkata}") String timeZone) {
	    return new KarthiJobRepository(ZoneId.of(timeZone));
	  }
}
