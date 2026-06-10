insert into users (username,password,email,enabled) values ('andrea.zaccanti@linearsystem.it','$2a$10$HU78NWoxd3GVwMai2hyZae45bW8mebvidUS2GCXck2R3EoxSzBDMi','andrea.zaccanti@linearsystem.it',1);
insert into authorities(username,authority) values ('andrea.zaccanti@linearsystem.it','ROLE_USER');
insert into users (username,password,email,enabled) values ('infoserviziweb@highteck.net','$2a$10$HU78NWoxd3GVwMai2hyZae45bW8mebvidUS2GCXck2R3EoxSzBDMi','infoserviziweb@highteck.net',1);
insert into authorities(username,authority) values ('infoserviziweb@highteck.net','ROLE_ADMIN');

-- Create the Groups
insert into groups1(group_name) values ('Users');
insert into groups1(group_name) values ('Administrators');

-- Map the Groups to Roles
insert into group_authorities(group_id, authority) select id,'ROLE_USER' from groups1 where group_name='Users';
insert into group_authorities(group_id, authority) select id,'ROLE_USER' from groups1 where group_name='Administrators';
insert into group_authorities(group_id, authority) select id,'ROLE_ADMIN' from groups1 where group_name='Administrators';

-- Map the users to Groups
insert into group_members(group_id, username) select id,'andrea.zaccanti@linearsystem.it' from groups1 where group_name='Users';
insert into group_members(group_id, username) select id,'infoserviziweb@highteck.net' from groups1 where group_name='Administrators';
