create table if not exists socks
(

    id serial primary key,
    color varchar(256) not null CHECK (color <> ''),
    cotton_part int not null check(cotton_part between 0 and 100),
    unique(color,cotton_part)
);

create table if not exists warehouse
(

    id serial primary key,
    quantity int not null check(quantity >= 0 ),
    socks_id bigint not null references socks(id) unique
    );

