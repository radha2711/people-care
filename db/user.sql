CREATE TABLE user (
  id bigint NOT NULL AUTO_INCREMENT,
  created_at datetime(6) DEFAULT NULL,
  password_hash varchar(255) NOT NULL,
  profile_id bigint DEFAULT NULL,
  role varchar(255) DEFAULT NULL,
  updated_at datetime(6) DEFAULT NULL,
  username varchar(255) NOT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY (username)
);