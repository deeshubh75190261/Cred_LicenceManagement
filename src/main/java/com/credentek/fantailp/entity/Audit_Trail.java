package com.credentek.fantailp.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "AUDIT_TRAIL")
public class Audit_Trail {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "AUDIT_ID_SEQ")
	@SequenceGenerator(name = "AUDIT_ID_SEQ", sequenceName = "AUDIT_ID_SEQ", allocationSize = 1)
	@Column(name = "ID")
	private Long id;

	@Column(name = "LAST_CHANGE_ID")
	private Long lastChangeId;

	@Column(name = "COLUMN_NAME")
	private String columnName;

	@Column(name = "NEW_VALUE")
	private String newValue;

	@Column(name = "OLD_VALUE")
	private String oldValue;

	@Column(name = "TABLE_NAME")
	private String tableName;

	public Long getLastChangeId() {
		return lastChangeId;
	}

	public void setLastChangeId(Long lastChangeId) {
		this.lastChangeId = lastChangeId;
	}

	public String getColumnName() {
		return columnName;
	}

	public void setColumnName(String columnName) {
		this.columnName = columnName;
	}

	public String getNewValue() {
		return newValue;
	}

	public void setNewValue(String newValue) {
		this.newValue = newValue;
	}

	public String getOldValue() {
		return oldValue;
	}

	public void setOldValue(String oldValue) {
		this.oldValue = oldValue;
	}

	public String getTableName() {
		return tableName;
	}

	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

}
