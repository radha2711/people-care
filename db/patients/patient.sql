CREATE TABLE patient (
  id bigint NOT NULL AUTO_INCREMENT,
  user_id bigint NOT NULL,
  created_at datetime(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
  first_name varchar(255) NOT NULL,
  last_name varchar(255) NOT NULL,
  dob DATE  NOT NULL,
  gender enum('M', 'F', 'Other') NOT NULL,
  patient_type enum('in', 'out') NOT NULL,
  updated_at datetime(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
  contact_info varchar(255) NOT NULL,
  address varchar(255) NOT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY (user_id)
);