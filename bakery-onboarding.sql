-- ============================================================================
-- Crème & Crumb — Multi-Tenant Onboarding SQL (MySQL `multitenet` DB)
-- Mirrors onboarding-template.sql so the bakery resolves identically to
-- Secure-Vista via Origin header -> company.domain (public) and JWT -> company_id (admin).
-- All menu images are hosted on Cloudinary (do6v2ghbb).
-- ============================================================================

USE multitenet;

-- Set this to the exact origin where you run the bakery storefront (no http://, no trailing /)
-- Matches bakery/.vscode/settings.json ("liveServer.settings.port": 5502)
SET @bakery_domain = '127.0.0.1:5502';

-- ── STEP 1: Register Bakery Tenant ─────────────────────────────────────────
-- (Skip this INSERT if your bakery company row already exists!)
INSERT INTO company (
    name, city, founded_year, yards_served, years_experience,
    phone, email, about_text, address, domain,
    auto_schedule_enabled, busy_threshold, full_threshold,
    promo_enabled, promo_text, instagram, address_line2,
    weekday_hours, weekend_hours, closed_note, delivery_fee, lead_time_hours
)
VALUES (
    'Crème & Crumb Patisserie',
    'New York, NY',
    2019,
    18400,
    7,
    '(212) 555-0194',
    'hello@cremeandcrumb.com',
    'We believe a celebration cake should taste even better than it photographs—cloud-soft, gently sweet, and perfumed with real orchard fruit and botanicals.',
    '214 Blossom Lane, Suite B',
    @bakery_domain,
    true, 3, 6,
    true,
    'Winter & Holiday Pre-Orders Now Open — Same-day local courier & nationwide chilled shipping.',
    '@cremeandcrumb',
    'Willowbrook District, NY 10012',
    'Tue – Fri: 8:30 AM – 6:30 PM',
    'Sat – Sun: 9:00 AM – 7:00 PM',
    'Mon: Private Event Prep',
    12,
    48
);

SET @bakery_company_id = (SELECT id FROM company WHERE domain = @bakery_domain LIMIT 1);

-- ── STEP 2: Admin Login ────────────────────────────────────────────────────
-- Default password: ChangeMe123!  (BCrypt hash matches onboarding-template.sql)
INSERT INTO admin_users (email, password_hash, company_id)
VALUES (
    'owner@cremeandcrumb.com',
    '$2a$10$RQHhhX18peLISJc43dJ6.OTpTa6lXp7hwPZorj7tMl0xVI5UCgMy.',
    @bakery_company_id
);

-- ── STEP 3: Full 16-Item Cloudinary-Backed Bakery Menu ─────────────────────
INSERT INTO bakery_menu_items (
    category, category_label, name, description, price, whole_price,
    dietary_tags, image, stock, available, featured_in4x4,
    seasonal_cake, seasonal_type, servings, badge_text,
    sort_order, company_id
)
VALUES
(
    'slices', 'Cake Slices & Petit Gâteaux', 'Strawberry Rose Champagne',
    'Three-layer vanilla chiffon, wild strawberry compote, and whipped mascarpone buttercream.',
    10, 68, 'GF,NF', 'https://res.cloudinary.com/do6v2ghbb/image/upload/v1797856920/zdrfijovko67qb6a0lks.jpg',
    4, true, true, true, 'floral', 'Serves 8–10', 'Bestseller', 1, @bakery_company_id
),
(
    'slices', 'Cake Slices & Petit Gâteaux', 'Sicilian Pistachio & Raspberry',
    'Roasted Bronte pistachio crumb, tart ruby raspberry jam, and crushed pistachio crown.',
    11, 74, 'GF', 'https://res.cloudinary.com/do6v2ghbb/image/upload/v1797856919/fg8fwhxdm6iyiqyb9taw.jpg',
    6, true, true, true, 'nutty', 'Serves 8–10', 'Chef''s Pick', 2, @bakery_company_id
),
(
    'slices', 'Cake Slices & Petit Gâteaux', 'Honey Lemon Elderflower',
    'Bright Amalfi lemon curd layered with elderflower sponge and wildflower honey cream.',
    9, 64, 'GF,NF,V', 'https://res.cloudinary.com/do6v2ghbb/image/upload/v1797856918/fsvluxdb3xl2td0tf5uu.jpg',
    8, true, true, true, 'floral', 'Serves 8–10', 'Bright & Zesty', 3, @bakery_company_id
),
(
    'slices', 'Cake Slices & Petit Gâteaux', 'Earl Grey & Lavender Berry',
    'Steeped bergamot sponge, crushed blackberry preserves, and lilac vanilla bean frosting.',
    10, 70, 'NF,V', 'https://res.cloudinary.com/do6v2ghbb/image/upload/v1797856917/zstxglih2wdxrg4qdbzz.jpg',
    3, true, true, true, 'floral', 'Serves 8–10', 'Seasonal', 4, @bakery_company_id
),
(
    'slices', 'Cake Slices & Petit Gâteaux', 'White Chocolate Praline',
    'Individual glazed ivory ganache dome over crunchy hazelnut feuilletine and almond sponge.',
    12, 76, 'GF', 'https://res.cloudinary.com/do6v2ghbb/image/upload/v1797856917/gaikto0vdjlsfgh8taeg.jpg',
    7, true, true, true, 'nutty', 'Serves 10–12', 'Indulgent', 5, @bakery_company_id
),
(
    'slices', 'Cake Slices & Petit Gâteaux', 'Vanilla Bean Mille-Feuille',
    'Caramelized inverted puff pastry layered to order with silky Tahitian vanilla diplomat cream.',
    11, 40, 'NF', 'https://res.cloudinary.com/do6v2ghbb/image/upload/v1797856929/wl9mbfenhxjqqcytgm9p.jpg',
    9, true, true, false, NULL, NULL, NULL, 6, @bakery_company_id
),
(
    'slices', 'Cake Slices & Petit Gâteaux', 'Rose Macaron Celebration',
    'Signature blush vanilla buttercream tier crowned with garden roses, macarons, and gold leaf.',
    14, 82, 'GF', 'https://res.cloudinary.com/do6v2ghbb/image/upload/v1797856922/roer7l6fbdl18df8uylo.jpg',
    2, true, true, false, NULL, NULL, NULL, 7, @bakery_company_id
),
(
    'slices', 'Cake Slices & Petit Gâteaux', 'Pressed Flower Botanical',
    'Palette-knife ivory & blush sponge adorned with hand-pressed organic edible blooms.',
    13, 220, 'GF,NF,V', 'https://res.cloudinary.com/do6v2ghbb/image/upload/v1797856921/imesy7vxphwq2j6zgrlh.jpg',
    2, true, true, true, 'celebration', 'Serves 35–45', 'Three-Tier', 8, @bakery_company_id
),
(
    'pastries', 'Morning Pastries', 'Pistachio Rose Croissant',
    'Flaky cultured-butter croissant filled with pistachio frangipane and dried Damascus rose petals.',
    7, NULL, '', 'https://res.cloudinary.com/do6v2ghbb/image/upload/v1797856923/hviatsnwapxx2z8i8max.jpg',
    18, true, true, false, NULL, NULL, NULL, 9, @bakery_company_id
),
(
    'pastries', 'Morning Pastries', 'Cardamom & Berry Platter',
    'Warm honey cardamom morning bun, flaky berry mascarpone danish, and caramelized kouign-amann.',
    18, NULL, 'NF', 'https://res.cloudinary.com/do6v2ghbb/image/upload/v1797856930/th8mcfs3qxs6iph4dtsf.jpg',
    10, true, true, false, NULL, NULL, NULL, 10, @bakery_company_id
),
(
    'pastries', 'Morning Pastries', 'Atelier Morning Pipe Box',
    'Fresh-piped morning brioche & seasonal tartlets boxed in blush satin ribbon straight from the counter.',
    36, NULL, 'NF', 'https://res.cloudinary.com/do6v2ghbb/image/upload/v1797856916/ntyi9gr9tdrxcqtzgavc.jpg',
    5, true, true, false, NULL, NULL, NULL, 11, @bakery_company_id
),
(
    'cupcakes', 'Cupcakes & Macarons', 'Pastel Cupcake Quartet',
    'Four tall-piped cupcakes: Strawberry Rose, Lemon Elderflower, Pistachio, and Lilac Vanilla Bean.',
    22, NULL, 'GF', 'https://res.cloudinary.com/do6v2ghbb/image/upload/v1797856924/pyeetptuw2mrj31ksrf3.jpg',
    12, true, true, false, NULL, NULL, NULL, 12, @bakery_company_id
),
(
    'cupcakes', 'Cupcakes & Macarons', 'Pastel Macaron Ribbon Box',
    'Delicate almond meringue shells filled with rose lychee, pistachio, lavender, and salted honey.',
    21, NULL, 'GF', 'https://res.cloudinary.com/do6v2ghbb/image/upload/v1797856927/gflufubofdwd62b6ppeo.jpg',
    15, true, true, false, NULL, NULL, NULL, 13, @bakery_company_id
),
(
    'seasonal', 'Winter & Holiday', 'Ivory Velvet Winter Yule Log',
    'Snowy white-chocolate chestnut mousse rolled in vanilla chiffon with sugared cranberries & rosemary.',
    68, NULL, 'NF', 'https://res.cloudinary.com/do6v2ghbb/image/upload/v1797856925/jfzgatb9tu9wmgygf9ti.jpg',
    3, true, true, false, NULL, NULL, NULL, 14, @bakery_company_id
),
(
    'drinks', 'Coffee & Botanical Teas', 'Rose Cardamom Oat Latte',
    'Double-shot single-origin espresso with house-steeped damask rose syrup and creamy oat milk.',
    7, NULL, 'GF,V,NF', 'https://res.cloudinary.com/do6v2ghbb/image/upload/v1797856926/zy9pavgcvcslcwrx3ape.jpg',
    24, true, true, false, NULL, NULL, NULL, 15, @bakery_company_id
),
(
    'drinks', 'Coffee & Botanical Teas', 'Ceremonial Uji Matcha Cloud',
    'Stone-milled first-harvest matcha whisked over milk with whipped Madagascar vanilla cold foam.',
    7, NULL, 'GF,NF', 'https://res.cloudinary.com/do6v2ghbb/image/upload/v1797856928/hvzdv5a5egxeryl5on20.jpg',
    28, true, true, false, NULL, NULL, NULL, 16, @bakery_company_id
);

-- ── STEP 4: Starter Size Tiers ─────────────────────────────────────────────
INSERT INTO bakery_menu_sizes (label, price, sort_order, menu_item_id)
VALUES
('Single Slice', 10, 0, (SELECT id FROM bakery_menu_items WHERE name = 'Strawberry Rose Champagne' AND company_id = @bakery_company_id LIMIT 1)),
('Duo Box (2 Slices)', 19, 1, (SELECT id FROM bakery_menu_items WHERE name = 'Strawberry Rose Champagne' AND company_id = @bakery_company_id LIMIT 1)),
('6" Whole Cake', 68, 2, (SELECT id FROM bakery_menu_items WHERE name = 'Strawberry Rose Champagne' AND company_id = @bakery_company_id LIMIT 1)),
('Single Slice', 11, 0, (SELECT id FROM bakery_menu_items WHERE name = 'Sicilian Pistachio & Raspberry' AND company_id = @bakery_company_id LIMIT 1)),
('6" Whole Cake', 74, 1, (SELECT id FROM bakery_menu_items WHERE name = 'Sicilian Pistachio & Raspberry' AND company_id = @bakery_company_id LIMIT 1)),
('Single Slice', 9, 0, (SELECT id FROM bakery_menu_items WHERE name = 'Honey Lemon Elderflower' AND company_id = @bakery_company_id LIMIT 1)),
('6" Whole Cake', 64, 1, (SELECT id FROM bakery_menu_items WHERE name = 'Honey Lemon Elderflower' AND company_id = @bakery_company_id LIMIT 1)),
('Box of 6', 21, 0, (SELECT id FROM bakery_menu_items WHERE name = 'Pastel Macaron Ribbon Box' AND company_id = @bakery_company_id LIMIT 1)),
('Ribbon Box of 12', 39, 1, (SELECT id FROM bakery_menu_items WHERE name = 'Pastel Macaron Ribbon Box' AND company_id = @bakery_company_id LIMIT 1));

-- ── STEP 5: Starter Reviews ────────────────────────────────────────────────
INSERT INTO reviews (reviewer_name, reviewer_city, stars, text, approved, submitted_at, company_id)
VALUES
(
    'Elena M.', 'Bridal Shower · 8" Gathering', 5,
    'The Strawberry Rose Champagne cake looked straight out of a magazine, and somehow tasted even dreamier. Not overly sweet—our guests asked for seconds.',
    true, NOW(), @bakery_company_id
),
(
    'Maya Chen', 'Birthday Pickup · Lemon Elderflower', 5,
    'Ordered the Gluten-Free Honey Lemon Elderflower cake and nobody could believe it was GF. The matcha cloud latte at pickup was incredible too!',
    false, NOW(), @bakery_company_id
);
