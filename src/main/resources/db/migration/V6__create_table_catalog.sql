
create table tb_catalog(
    id bigserial primary key,
    service_id bigint not null,
    category vehicle_category not null,
    duration_in_minutes integer not null,
    price_in_cents bigint not null,
    created_at timestamptz not null default current_timestamp,
    updated_at timestamptz not null default current_timestamp,

    constraint fk_tb_catalog_service
                       foreign key (service_id) references tb_service (id) on delete RESTRICT ,

    constraint uk_tb_catalog_service_category
                       unique (service_id, category),

    constraint ck_tb_catalog_duration_positive
                       check ( duration_in_minutes > 0 ),
    constraint ck_tb_catalog_price_positive
                       check ( price_in_cents > 0 )
);
