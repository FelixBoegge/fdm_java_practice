--authors
insert into Author (id, firstName, lastName, biography) values (nextval('author_id_seq'), 'Herman', 'Melville', 'Wrote a book about a whale');
insert into Author (id, firstName, lastName, biography) values (nextval('author_id_seq'), 'Erich', 'Gamma', 'a Swiss computer scientist.');
insert into Author (id, firstName, lastName, biography) values (nextval('author_id_seq'), 'John ', 'Vlissides', 'Software Engineer, number 4 of the Gang of Four');
insert into Author (id, firstName, lastName, biography) values (nextval('author_id_seq'), 'Richard ', 'Helm', ' Software developer. In 2006 he was awarded the Dahl–Nygaard Prize');
insert into Author (id, firstName, lastName, biography) values (nextval('author_id_seq'), 'Ralph ', 'Johnson', 'a Research Associate Professor');

--book
insert into Book(id, title, isbn, publicationDate, pages) values (nextval('book_id_seq'), 'Moby Dick', '12345', parsedatetime('01/05/1851', 'dd/MM/yyyy'), 300);
insert into Book(id, title, isbn, publicationDate, pages) values (nextval('book_id_seq'), 'Design Patterns', '12346', parsedatetime('01/05/1995', 'dd/MM/yyyy'), 400);

--book authors
insert into book_author(book_id, author_id) values(1,1);
insert into book_author(book_id, author_id) values(2,2);
insert into book_author(book_id, author_id) values(2,3);
insert into book_author(book_id, author_id) values(2,4);
insert into book_author(book_id, author_id) values(2,5);

--book reviews
insert into BookReview (id, content, rating) values (nextval('review_id_seq'), 'Best book ever.', '5');
insert into BookReview (id, content, rating) values (nextval('review_id_seq'), 'Worst book ever.', '1');
insert into BookReview (id, content, rating) values (nextval('review_id_seq'), 'Enjoyed it mainly, but has room for improvement.', '3');
insert into BookReview (id, content, rating) values (nextval('review_id_seq'), 'One of the best books in that genre.', '4');

--categories
insert into Category (id, categoryType) values (nextval('category_id_seq'), 'Horror');
insert into Category (id, categoryType) values (nextval('category_id_seq'), 'Drama');
insert into Category (id, categoryType) values (nextval('category_id_seq'), 'Action-Horror');

--publishers
insert into Publisher (id, name, address) values (nextval('publisher_id_seq'), 'Springer', 'Main Square 14');
insert into Publisher (id, name, address) values (nextval('publisher_id_seq'), 'Penguin', 'Sunset Av. 51');