create domain vehicle_category as text
    constraint ck_vehicle_category_valid check (value in ('HATCH', 'SEDAN', 'SUV', 'PICKUP_SMALL', 'PICKUP_MEDIUM', 'PICKUP_LARGE'));
