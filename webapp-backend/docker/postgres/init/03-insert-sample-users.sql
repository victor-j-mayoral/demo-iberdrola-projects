INSERT INTO "demo_iberdrola"."users"
    (name, email, password_hash, address, phone_number)
VALUES
    (
        'Ana García',
        'ana.garcia@example.com',
        '$2a$12$5vL.yskA8s5aSDXKfpnzM.UUinqr57kKc5QEbpeENYEc0sZ5jvR/2',
        'Madrid, Spain',
        '+34600111222',
        NULL
    ),
    (
        'Luis Pérez',
        'luis.perez@example.com',
        '$2a$12$RFJ4Gswykwvt8ywHiLy68.ecA.OtZ3dRlHhwsZ6wwyErZNUtcD21G',
        'La Manga del Mar Menor, Murcia',
        NULL,
        NULL
    ),
    (
        'Víctor Alegre',
        'victor.alegre@example.com',
        '$2a$12$hmULmIxdlhr0PrpOngFZXOuzIchscn8FjukMZTM8DsShsFuKUucDO',
        'Calle de la Aceituna, 8. Móstoles - Madrid, Spain',
        '+34666554433',
        NULL
    );