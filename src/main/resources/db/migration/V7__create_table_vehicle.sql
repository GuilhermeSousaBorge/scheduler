create table tb_vehicle(
    id bigserial primary key,
    owner_id bigint not null,
    is_active boolean not null default true,
    brand varchar(50) not null,
    model varchar(150) not null,
    plate varchar(7) not null ,
    category vehicle_category not null,
    created_at timestamptz not null default current_timestamp,
    updated_at timestamptz not null default current_timestamp,

    constraint fk_tb_vehicle_owner
                       foreign key (owner_id) references tb_user(id) on delete restrict,

    constraint ck_tb_vehicle_brand_not_blank
        check ( length(trim(brand)) > 0),
    constraint ck_tb_vehicle_model_not_blank
        check ( length(trim(model)) > 0),

    constraint ck_tb_vehicle_valid_plate
                       check ( plate ~ '^[A-Z]{3}[0-9][A-Z0-9][0-9]{2}$')

);

create index idx_tb_vehicle_owner ON tb_vehicle (owner_id);
create unique index uk_tb_vehicle_plate_active
    on tb_vehicle (plate)
    where is_active = true;
