create table tb_service(
    id Bigserial primary key,
    name varchar(50) not null,
    description varchar(255) not null,
    is_active boolean not null default true,
    created_at timestamptz not null default current_timestamp,
    updated_at timestamptz not null default current_timestamp
);

create unique index uk_tb_service_name_active
    on tb_service (upper(trim(name)))
    where is_active = true;

alter table tb_service add constraint ck_tb_service_name_not_blank check ( length(trim(name)) > 0);

alter table tb_service add constraint ck_tb_service_description_not_blank check ( length(trim(description)) > 0);
