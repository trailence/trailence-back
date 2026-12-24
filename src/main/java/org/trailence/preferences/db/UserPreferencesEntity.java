package org.trailence.preferences.db;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.sql.Column;

import io.r2dbc.postgresql.codec.Json;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table("user_preferences")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserPreferencesEntity {

	@Id
	private String email;
	
	private String lang;
	private Short distanceUnit;
	private Short hourFormat;
	private Short dateFormat;
	private Short theme;
	
	private Integer traceMinMeters;
	private Long traceMinMillis;
	
	private Integer offlineMapMaxKeepDays;
	private Short offlineMapMaxZoom;
	
	private Long estimatedBaseSpeed;
	private Long longBreakMinimumDuration;
	private Long longBreakMaximumDistance;
	
	private Integer photoMaxPixels;
	private Short photoMaxQuality;
	private Integer photoMaxSizeKB;
	private Integer photoCacheDays;
	
	private String alias;
	
	private Json elevationCalibration;
	private Json trailFilters;
	
	public static final org.springframework.data.relational.core.sql.Table TABLE = org.springframework.data.relational.core.sql.Table.create("user_preferences");
	public static final Column COL_EMAIL = Column.create("email", TABLE);
	public static final Column COL_LANG = Column.create("lang", TABLE);

}
