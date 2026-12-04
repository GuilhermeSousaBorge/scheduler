create domain vehicle_category as text
    constraint valid_category check (value in ('HATCH', 'SEDAN', 'SUV', 'PICKUP_SMALL', 'PICKUP_MEDIUM', 'PICKUP_LARGE'));
