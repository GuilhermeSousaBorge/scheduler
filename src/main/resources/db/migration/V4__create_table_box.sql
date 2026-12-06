create table tb_box(
   id Bigserial primary key,
   name varchar(50) not null,
   is_active boolean not null default true,
   created_at timestamptz not null default current_timestamp,
   updated_at timestamptz not null default current_timestamp
);

create unique index uk_tb_box_name_active
    on tb_box (upper(trim(name)))
    where is_active = true;

alter table tb_box add constraint ck_tb_box_name_not_blank check ( length(trim(name)) > 0 );