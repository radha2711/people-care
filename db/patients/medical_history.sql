CREATE TABLE medical_history (
  id bigint NOT NULL AUTO_INCREMENT,
  record_date datetime(6) DEFAULT NULL,
  disease varchar(255) NOT NULL,
  patient_id bigint DEFAULT NULL,
  prescription_summary varchar(255) DEFAULT NULL,
  visit_notes varchar(255) DEFAULT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY (patient_id)
);