INSERT INTO "demo_iberdrola"."users"
    (name, email, password_hash, address, phone_number, keycloak_subject)
VALUES
    (
        'Ana García',
        'ana.garcia@example.com',
        'xxxxx',
        'Madrid, Spain',
        '+34600111222',
        NULL
    ),
    (
        'Luis Pérez',
        'luis.perez@example.com',
        'yyyyy',
        'La Manga del Mar Menor, Murcia',
        NULL,
        NULL
    ),
    (
        'Víctor Alegre',
        'victor.alegre@example.com',
        'zzzzz',
        'Calle de la Aceituna, 8. Móstoles - Madrid, Spain',
        '+34666554433',
        NULL
    );