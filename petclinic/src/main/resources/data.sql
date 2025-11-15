INSERT INTO owner(first_Name,last_Name,address,city,telephone) VALUES ('George', 'Franklin', '110 W. Liberty St.', 'Madison', '6085551023');
INSERT INTO owner(first_Name,last_Name,address,city,telephone) VALUES ('Betty', 'Davis', '638 Cardinal Ave.', 'Sun Prairie', '6085551749');
INSERT INTO owner(first_Name,last_Name,address,city,telephone) VALUES ('Eduardo', 'Rodriquez', '2693 Commerce St.', 'McFarland', '6085558763');
INSERT INTO owner(first_Name,last_Name,address,city,telephone) VALUES ('Harold', 'Davis', '563 Friendly St.', 'Windsor', '6085553198');
INSERT INTO owner(first_Name,last_Name,address,city,telephone) VALUES ('Peter', 'McTavish', '2387 S. Fair Way', 'Madison', '6085552765');
INSERT INTO owner(first_Name,last_Name,address,city,telephone) VALUES ('Jean', 'Coleman', '105 N. Lake St.', 'Monona', '6085552654');

INSERT INTO Pet_Type(pet_type_name) VALUES ('cat');
INSERT INTO Pet_Type(pet_type_name) VALUES ('dog');
INSERT INTO Pet_Type(pet_type_name) VALUES ('lizard');
INSERT INTO Pet_Type(pet_type_name) VALUES ('snake');
INSERT INTO Pet_Type(pet_type_name) VALUES ('bird');
INSERT INTO Pet_Type(pet_type_name) VALUES ('hamster');

INSERT INTO pet(pet_name,birth_date,type_id,owner_id) VALUES ('Leo', '2000-09-07', 1, 1);
INSERT INTO pet(pet_name,birth_date,type_id,owner_id) VALUES ('Basil', '2002-08-06', 6, 2);
INSERT INTO pet(pet_name,birth_date,type_id,owner_id) VALUES ('Rosy', '2001-04-17', 2, 3);
INSERT INTO pet(pet_name,birth_date,type_id,owner_id) VALUES ('Jewel', '2000-03-07', 2, 3);
INSERT INTO pet(pet_name,birth_date,type_id,owner_id) VALUES ('Iggy', '2000-11-30', 3, 4);
INSERT INTO pet(pet_name,birth_date,type_id,owner_id) VALUES ('George', '2000-01-20', 4, 5);
INSERT INTO pet(pet_name,birth_date,type_id,owner_id) VALUES ('Samantha', '1995-09-04', 1, 6);

INSERT INTO veterinarian(first_Name,last_Name) VALUES ('James', 'Carter');
INSERT INTO veterinarian(first_Name,last_Name) VALUES ('Helen', 'Leary');
INSERT INTO veterinarian(first_Name,last_Name) VALUES ('Linda', 'Douglas');
INSERT INTO veterinarian(first_Name,last_Name) VALUES ('Rafael', 'Ortega');
INSERT INTO veterinarian(first_Name,last_Name) VALUES ('Henry', 'Stevens');
INSERT INTO veterinarian(first_Name,last_Name) VALUES ('Sharon', 'Jenkins');

INSERT INTO Speciality(speciality_name) VALUES ('radiology');
INSERT INTO Speciality(speciality_name) VALUES ('surgery');
INSERT INTO Speciality(speciality_name) VALUES ('dentistry');
INSERT INTO Speciality(speciality_name) VALUES ('dermotology');

INSERT INTO vet_specialties(veterinarian_id,speciality_id) VALUES (1, 1);
INSERT INTO vet_specialties(veterinarian_id,speciality_id) VALUES (2, 2);
INSERT INTO vet_specialties(veterinarian_id,speciality_id) VALUES (3, 3);
INSERT INTO vet_specialties(veterinarian_id,speciality_id) VALUES (4, 4);
INSERT INTO vet_specialties(veterinarian_id,speciality_id) VALUES (5, 1);
INSERT INTO vet_specialties(veterinarian_id,speciality_id) VALUES (6, 4);

INSERT INTO visit(pet_id,date,description) VALUES (1, '2010-03-04', 'rabies shot');
INSERT INTO visit(pet_id,date,description) VALUES (4, '2011-03-04', 'rabies shot');
INSERT INTO visit(pet_id,date,description) VALUES (4, '2009-06-04', 'neutered');
INSERT INTO visit(pet_id,date,description) VALUES (7, '2008-09-04', 'spayed');
