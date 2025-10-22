USE people_care;
CREATE TABLE patient (
  id bigint NOT NULL AUTO_INCREMENT,
  patient_id varchar(255),
  created_at datetime(6) DEFAULT NULL,
  first_name varchar(255) NOT NULL,
  last_name varchar(255) NOT NULL,
  dob DATE  NOT NULL,
  gender enum('M', 'F', 'Other') NOT NULL,
  patient_type enum('IN', 'OUT') NOT NULL,
  updated_at datetime(6) DEFAULT NULL,
  contact_info varchar(255) NOT NULL,
  address varchar(255) NOT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY (patient_id)
);