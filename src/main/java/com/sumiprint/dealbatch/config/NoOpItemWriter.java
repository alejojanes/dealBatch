package com.sumiprint.dealbatch.config;

import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;

public class NoOpItemWriter<T> implements ItemWriter<T> {
	

	@Override
	public void write(Chunk<? extends T> chunk) throws Exception {
	}
}

