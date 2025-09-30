INSERT INTO additional_information(cv_id, additional_information, hobby)
VALUES (1, 'additional information', 'hobby');

INSERT INTO awards(additional_information_id, date, description, issuer, title, link)
VALUES (1, '2020-02-01', 'description1', 'issuer1', 'title1', 'link1'),
       (1, '2020-02-01', 'description2', 'issuer2', 'title2', 'link2');