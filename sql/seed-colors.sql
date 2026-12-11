USE [ColorServerDb];
GO

INSERT INTO color (name, color_value)
SELECT seed.name, seed.color_value
FROM (VALUES
    (N'Red', N'#FF0000'),
    (N'Green', N'#008000'),
    (N'Blue', N'#0000FF'),
    (N'Gold', N'#FFD700')
) AS seed(name, color_value)
WHERE NOT EXISTS (
    SELECT 1
    FROM color AS existing
    WHERE existing.name = seed.name
);
GO

USE [ColorClientDb];
GO

INSERT INTO color (name, color_value)
SELECT seed.name, seed.color_value
FROM (VALUES
    (N'Red', N'#FF0000'),
    (N'Green', N'#008000'),
    (N'Blue', N'#0000FF'),
    (N'Gold', N'#FFD700')
) AS seed(name, color_value)
WHERE NOT EXISTS (
    SELECT 1
    FROM color AS existing
    WHERE existing.name = seed.name
);
GO
