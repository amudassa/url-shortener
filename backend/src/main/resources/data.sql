

-- THIS FILE IS AI GENEREATED, I fed the schema to the database to create this as it can be tedious and I am not a db admin.  -- 


INSERT INTO links (id, slug, target_url, created_at, updated_at)
VALUES (1, 'github', 'https://github.com', '2026-02-01 10:00:00', '2026-02-01 10:00:00')
ON CONFLICT (id) DO NOTHING;

INSERT INTO links (id, slug, target_url, created_at, updated_at)
VALUES (2, 'mdn-docs', 'https://developer.mozilla.org/en-US/', '2026-02-03 14:00:00', '2026-02-03 14:00:00')
ON CONFLICT (id) DO NOTHING;

INSERT INTO links (id, slug, target_url, created_at, updated_at)
VALUES (3, 'example', 'https://example.com/a/long/path/to/shorten', '2026-02-05 09:00:00', '2026-02-05 09:00:00')
ON CONFLICT (id) DO NOTHING;

-- Seed clicks for link 1 (github) over last 7 days
INSERT INTO clicks (link_id, clicked_at, user_agent)
SELECT 1, NOW() - (d || ' days')::interval + (h || ' hours')::interval,
       CASE h % 3
           WHEN 0 THEN 'Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) Chrome/120.0.0.0'
           WHEN 1 THEN 'Mozilla/5.0 (iPhone; CPU iPhone OS 17_0) Safari/605.1.15'
           ELSE 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) Firefox/121.0'
       END
FROM generate_series(6, 0, -1) AS d,
     generate_series(1, 2 + d) AS h
WHERE NOT EXISTS (SELECT 1 FROM clicks WHERE link_id = 1 LIMIT 1);

-- Seed clicks for link 2 (mdn-docs)
INSERT INTO clicks (link_id, clicked_at, user_agent)
SELECT 2, NOW() - (d || ' days')::interval + (h || ' hours')::interval,
       CASE h % 3
           WHEN 0 THEN 'Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) Chrome/120.0.0.0'
           WHEN 1 THEN 'Mozilla/5.0 (iPhone; CPU iPhone OS 17_0) Safari/605.1.15'
           ELSE 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) Firefox/121.0'
       END
FROM generate_series(6, 0, -1) AS d,
     generate_series(1, 4 + d) AS h
WHERE NOT EXISTS (SELECT 1 FROM clicks WHERE link_id = 2 LIMIT 1);

-- Seed clicks for link 3 (example)
INSERT INTO clicks (link_id, clicked_at, user_agent)
SELECT 3, NOW() - (d || ' days')::interval + (h || ' hours')::interval,
       CASE h % 3
           WHEN 0 THEN 'Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) Chrome/120.0.0.0'
           WHEN 1 THEN 'Mozilla/5.0 (iPhone; CPU iPhone OS 17_0) Safari/605.1.15'
           ELSE 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) Firefox/121.0'
       END
FROM generate_series(6, 0, -1) AS d,
     generate_series(1, 6 + d) AS h
WHERE NOT EXISTS (SELECT 1 FROM clicks WHERE link_id = 3 LIMIT 1);

-- Reset sequence to avoid conflicts with seeded data
SELECT setval('links_id_seq', (SELECT COALESCE(MAX(id), 0) FROM links));
