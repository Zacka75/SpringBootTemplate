create table users (
	username varchar(256) not null primary key,
	password varchar(256) not null,
	email varchar(256) not null,
	enabled boolean not null
);
create table authorities (
	id bigint not null AUTO_INCREMENT primary key,
	username varchar(256) not null,
	authority varchar(256) not null,
	constraint fk_authorities_users
	foreign key(username) references users(username)
);
create table groups1 (
	id bigint not null AUTO_INCREMENT primary key,
	group_name varchar(256) not null
);
create table group_authorities (
	group_id bigint not null,
	authority varchar(256) not null,
	constraint fk_group_authorities_group
    foreign key(group_id) references groups1(id)
);

create table group_members (
	id bigint not null AUTO_INCREMENT primary key,
	username varchar(256) not null,
	group_id bigint not null,
	constraint fk_group_members_group
	foreign key(group_id) references groups1(id)
);
