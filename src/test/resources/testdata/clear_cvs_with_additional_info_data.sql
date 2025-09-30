DELETE FROM awards
WHERE additional_information_id = 1;

DELETE FROM additional_information
WHERE cv_id = 1;

DELETE FROM cvs
WHERE id = 1;