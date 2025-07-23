package com.sumiprint.dealbatch.config;

import com.sumiprint.dealbatch.listener.JobListener;
import com.sumiprint.dealbatch.model.ControlProcess;
import com.sumiprint.dealbatch.model.sofsin.Negocio;
import com.sumiprint.dealbatch.processor.DealProcessor;
import com.sumiprint.dealbatch.repository.ControlProcessRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.*;
import org.springframework.batch.core.configuration.BatchConfigurationException;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.launch.support.TaskExecutorJobLauncher;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.repository.support.JobRepositoryFactoryBean;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.database.BeanPropertyItemSqlParameterSourceProvider;
import org.springframework.batch.item.database.JdbcBatchItemWriter;
import org.springframework.batch.item.database.JdbcPagingItemReader;
import org.springframework.batch.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.batch.item.database.support.SqlPagingQueryProviderFactoryBean;
import org.springframework.batch.item.support.CompositeItemWriter;
import org.springframework.batch.item.support.builder.CompositeItemWriterBuilder;
import org.springframework.batch.support.DatabaseType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;
import java.nio.charset.StandardCharsets;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Configuration
@EnableBatchProcessing
public class BatchConfig {

    @Autowired
    private DataSource dataSource;
    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private PlatformTransactionManager transactionManager;
    @Autowired
    private JobListener jobListener;
    @Autowired
    private ControlProcessRepository controlProcessRepository;

    @Value("${query.event.cursor}")
    private String queryEventCursor;

    @Value("${query.event.cursor.update}")
    private String queryEventCursorUpdate;

    @Value("${jdbc.paging.item.reader.fetch.size}")
    private int readeFetchSize;

    @Value("${query.event.select.clause}")
    private String querySetSelectClause;

    @Value("${query.event.from.clause}")
    private String querySetFromClause;

    @Value("${query.event.where.clause}")
    private String querySetWhereClause;

    @Value("${query.event.sort.key}")
    private String querySetSortKey;

    private static final ConcurrentHashMap<String, Negocio> globalItemMap = new ConcurrentHashMap<>();

    private static final Logger log = LoggerFactory.getLogger(BatchConfig.class);

    private static final String PROCESS = "DEALS";

    public JobLauncher jobLauncher() throws Exception {
        TaskExecutorJobLauncher taskExecutorJobLauncher = new TaskExecutorJobLauncher();
        taskExecutorJobLauncher.setJobRepository(jobRepository());
        try {
            taskExecutorJobLauncher.afterPropertiesSet();
            return taskExecutorJobLauncher;
        }
        catch (Exception e) {
            throw new BatchConfigurationException("Unable to configure the default job launcher", e);
        }
    }

    public JobRepository jobRepository() throws Exception {
        JobRepositoryFactoryBean factory = new JobRepositoryFactoryBean();
        factory.setDataSource(dataSource);
        factory.setTransactionManager(transactionManager);
        factory.setDatabaseType(DatabaseType.SQLSERVER.toString());
        factory.setCharset(StandardCharsets.UTF_8);
        factory.afterPropertiesSet();
        return factory.getObject();
    }

    @Bean
    public JdbcPagingItemReader<Negocio> reader() {
        JdbcPagingItemReader<Negocio> reader = new JdbcPagingItemReader<>();
        reader.setName("the-reader");
        reader.setDataSource(dataSource);
        reader.setFetchSize(readeFetchSize);
        reader.setPageSize(readeFetchSize);
        reader.setMaxItemCount(readeFetchSize);

        SqlPagingQueryProviderFactoryBean queryProvider = new SqlPagingQueryProviderFactoryBean();
        queryProvider.setDataSource(dataSource);
        queryProvider.setSelectClause(querySetSelectClause);
        queryProvider.setFromClause(querySetFromClause);
        queryProvider.setWhereClause(querySetWhereClause);
        queryProvider.setSortKey(querySetSortKey);

        reader.setRowMapper((ResultSet resultSet, int rowNum) -> {
            Negocio negocio = new Negocio();
            negocio.setId(resultSet.getLong("numrow"));
            negocio.setNumfactura(resultSet.getString("numinvoice"));
            negocio.setNombrenegocio(resultSet.getString("nombrenegocio"));
            negocio.setPrecio(resultSet.getBigDecimal("preciototal"));
            negocio.setMoneda(resultSet.getString("moneda"));
            negocio.setIdvendedor(resultSet.getString("idvendedor"));
            negocio.setNombrevendedor(resultSet.getString("nombrevendedor"));
            negocio.setNitcliente(resultSet.getString("nitcliente"));
            negocio.setNombrecliente(resultSet.getString("nombrecliente"));
            negocio.setFechaexp(String.valueOf(resultSet.getDate("fechaexp")));
            negocio.setTipopedi(resultSet.getString("tipopedi"));
            negocio.setNumpedi(resultSet.getString("numpedi"));
            return negocio;
        });

        try {
            reader.setQueryProvider(queryProvider.getObject());
        } catch (Exception e) {
            log.error("Error al configurar el proveedor de consultas", e);
        }
        return reader;
    }

    @Bean
    DealProcessor processor() {
        return new DealProcessor() {
            @Override
            public ControlProcess process(Negocio item) throws Exception{

                globalItemMap.compute("globalItem", (key, currentValue) -> {
                    if (currentValue == null || item.getId() > currentValue.getId()) {
                        log.info("Updating globalItem with new item: {}", item);
                        return item;
                    }
                    return currentValue;
                });
                return super.process(item);
            }
        };
    }

    @Bean
    JdbcBatchItemWriter<ControlProcess> writer(DataSource dataSource) {
        log.info("Actualizando control process!");
        return new JdbcBatchItemWriterBuilder<ControlProcess>()
                .itemSqlParameterSourceProvider(new BeanPropertyItemSqlParameterSourceProvider<>())
                .sql(queryEventCursorUpdate)
                .dataSource(dataSource)
                .build();
    }

    @Bean
    CompositeItemWriter<ControlProcess> compositeItemWriter() {
        return new CompositeItemWriterBuilder<ControlProcess>()
                .delegates(Arrays.asList(new NoOpItemWriter<>()))
                .build();
    }

    @Bean
    Job importUserJob() throws Exception {
        return new JobBuilder("deal-job", jobRepository())
                .incrementer(new RunIdIncrementer())
                .listener(jobListener)
                .start(step1())
                .build();
    }

    private Map<String, Object> getUpdatedCursorParameters() {
        ControlProcess cursor = jdbcTemplate.queryForObject(
                queryEventCursor,
                new BeanPropertyRowMapper<>(ControlProcess.class)
        );
        Map<String, Object> parameterValues = new HashMap<>();
        parameterValues.put("lastid", cursor.getLastId());
        parameterValues.put("lastdate", cursor.getLastDate());
        parameterValues.put("process", PROCESS);
        log.info("Cursor actualizado en el proceso batch: startCursorId = {}, lastDate = {}", cursor.getLastId(), cursor.getLastDate());
        return parameterValues;
    }

    @Bean
    Step step1() throws Exception {
        return new StepBuilder("step-deal", jobRepository())
                .<Negocio, ControlProcess>chunk(50, transactionManager)
                .reader(reader())
                .processor(processor())
                .writer(compositeItemWriter())
                .listener(new StepExecutionListener() {
                    @Override
                    public void beforeStep(StepExecution stepExecution) {
                        Map<String, Object> parameters = getUpdatedCursorParameters();
                        JdbcPagingItemReader<Negocio> pagingreader = reader();
                        pagingreader.setParameterValues(parameters);
                    }
                    @Override
                    public ExitStatus afterStep(StepExecution stepExecution) {
                        log.info("El after");
                        try {
                            Negocio latestItem = globalItemMap.get("globalItem");
                            if (latestItem != null && latestItem.getId() != null) {
                                log.info("Datos {}-{}/{}/{}",queryEventCursorUpdate,LocalDateTime.now(),latestItem.getId(),PROCESS);
                                int rowsAffected = controlProcessRepository.updateControl(LocalDateTime.now(),latestItem.getId(),PROCESS);

                                log.info("Se actualiza cursor en BD con cursor_id: {} last_date: {} filas {}",
                                        latestItem.getId(),
                                        LocalDateTime.now(),rowsAffected);
                            }
                            globalItemMap.clear();
                        } catch (RuntimeException e) {
                            log.error("Error al escribir los elementos en la BD al finalizar el step", e);
                            return ExitStatus.FAILED;
                        }
                        return ExitStatus.COMPLETED;
                    }
                })
                .transactionManager(transactionManager)
                .build();
    }

    @Scheduled(fixedRateString = "${spring.task.time}")
    public void performBatchJob() throws Exception {
        log.info("Ejecutando SCHEDULER!!!");
        JobParameters params = new JobParametersBuilder()
                .addString("deals-job", String.valueOf(System.currentTimeMillis())).toJobParameters();
        jobLauncher().run(importUserJob(), params);
    }

}
