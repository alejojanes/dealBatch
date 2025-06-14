package com.sumiprint.dealbatch.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;

//@Component
public class BatchScheduler {

	@Autowired
    private JobLauncher jobLauncher; 
  
    @Autowired
    private Job job;
    
    private static final Logger log = LoggerFactory.getLogger(BatchScheduler.class);
	
    @Scheduled(fixedRate = 60000) // Schedule at midnight daily 
    public void performBatchJob() throws Exception { 
        log.info("Ejecutando SCHEDULER!!!");
    	JobParameters params = new JobParametersBuilder() 
                .addString("invoice-batch", String.valueOf(System.currentTimeMillis()))
                .toJobParameters(); 
        jobLauncher.run(job, params);
    } 
}
