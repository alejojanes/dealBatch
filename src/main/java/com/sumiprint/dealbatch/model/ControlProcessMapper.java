package com.sumiprint.dealbatch.model;

import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.ZoneId;

public class ControlProcessMapper implements RowMapper<ControlProcess>{

	@Override
	public ControlProcess mapRow(ResultSet rs, int rowNum) throws SQLException {
		ControlProcess eventCursor = new ControlProcess();
		eventCursor.setLastId(rs.getString("lastId"));
		eventCursor.setProcess(rs.getString("process"));
		eventCursor.setLastDate(rs.getDate("lastDate").toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime());
		return eventCursor;
	}
	
}
