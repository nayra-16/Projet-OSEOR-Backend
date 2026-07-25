-- Insertion des statistiques
INSERT INTO stat (label, value, icon) VALUES ('+100 entreprises accompagnées', '100+', 'fas fa-building');
INSERT INTO stat (label, value, icon) VALUES ('+50 projets financés', '50+', 'fas fa-project-diagram');
INSERT INTO stat (label, value, icon) VALUES ('+100 sous secteurs couverts', '100+', 'fas fa-th-large');
INSERT INTO stat (label, value, icon) VALUES ('+100 missions réalisées', '100+', 'fas fa-tasks');

-- Insertion des expertises
INSERT INTO service (title, description, icon) VALUES ('Investissements Stratégiques', 'Nous injectons des fonds propres pour soutenir votre croissance et renforcer votre structure financière.', 'fas fa-chart-line');
INSERT INTO service (title, description, icon) VALUES ('Ingénierie financière', 'Conseils experts pour optimiser votre structure de capital et faciliter vos levées de fonds.', 'fas fa-calculator');
INSERT INTO service (title, description, icon) VALUES ('Gouvernance & Performance', 'Accompagnement dans la définition et l''exécution de votre vision à long terme.', 'fas fa-lightbulb');
INSERT INTO service (title, description, icon) VALUES ('Digitalisation & Influence', 'Renforcement de vos capacités opérationnelles et managériales pour une excellence durable.', 'fas fa-tools');

-- Insertion des secteurs
INSERT INTO secteur (name, image_url) VALUES ('Énergie', 'assets/energie.jpg');
INSERT INTO secteur (name, image_url) VALUES ('Industrie', 'assets/industrie.jpg');
INSERT INTO secteur (name, image_url) VALUES ('Services', 'assets/services.jpg');

-- Insertion des entreprises (16 au total)
-- ============= ÉNERGIE (8) =============
INSERT INTO entreprise (name, secteur, description, logo_url, official_site) VALUES ('ZIH — ZENER International Holding', 'Énergie', 'Holding énergie du Groupe ZENER spécialisée dans les investissements, infrastructures de stockage, transport de combustible et solutions énergétiques diversifiées.', 'assets/images/partners/zih.png', NULL);
INSERT INTO entreprise (name, secteur, description, logo_url, official_site) VALUES ('ZENER TOGO SA', 'Énergie', 'Filiale spécialisée dans l’importation, le stockage et la distribution des produits pétroliers, GPL, lubrifiants et accessoires du gaz.', 'assets/images/partners/zener .png', 'https://zener.tg/');
INSERT INTO entreprise (name, secteur, description, logo_url, official_site) VALUES ('POWER LINK SOLUTIONS SA', 'Énergie', 'Entreprise spécialisée dans le trading, le stockage et les infrastructures de gaz butane avec dépôt gazier en zone portuaire.', 'assets/images/partners/pls.png', 'https://pls.tg/');
INSERT INTO entreprise (name, secteur, description, logo_url, official_site) VALUES ('POWER & GAS STORAGE SA', 'Énergie', 'Entreprise spécialisée dans le stockage de propane, terminaux gaziers et solutions énergétiques destinées au secteur industriel.', 'assets/images/partners/pgs.png', 'https://pgs.tg/');
INSERT INTO entreprise (name, secteur, description, logo_url, official_site) VALUES ('DIWA INDUSTRIES SA', 'Énergie', 'Filiale spécialisée dans la production et commercialisation d’emballages et contenants métalliques certifiée ISO 9001/2025.', 'assets/images/partners/diwa-indus.png', 'https://diwaindustries.tg/');
INSERT INTO entreprise (name, secteur, description, logo_url, official_site) VALUES ('BLUEN SA', 'Énergie', 'Filiale de développement de solutions d’énergies renouvelables, solutions solaires et transition énergétique.', 'assets/images/partners/bluen.png', 'https://bluen.tg/');
INSERT INTO entreprise (name, secteur, description, logo_url, official_site) VALUES ('ZENER BENIN SA', 'Énergie', 'Filiale créée en 2023 spécialisée dans la distribution de produits pétroliers, GPL et développement énergétique au Bénin.', 'assets/images/partners/zih.png', NULL);
INSERT INTO entreprise (name, secteur, description, logo_url, official_site) VALUES ('ZEN GRUPO LDA', 'Énergie', 'Acteur dominant du secteur pétrolier et gazier en Guinée-Bissau spécialisé dans le stockage et la distribution énergétique.', 'assets/images/partners/zih.png', NULL);

-- ============= SERVICES (5) =============
INSERT INTO entreprise (name, secteur, description, logo_url, official_site) VALUES ('KAPI CONSULT', 'Services', 'Cabinet spécialisé dans le conseil stratégique et l’assistance technique.', 'assets/images/partners/kapiconsult.png', 'https://kapiconsult.tg/');
INSERT INTO entreprise (name, secteur, description, logo_url, official_site) VALUES ('DIWA INTERNATIONAL', 'Services', 'Spécialiste des équipements automobiles et industriels.', 'assets/images/partners/diwa-indus.png', NULL);
INSERT INTO entreprise (name, secteur, description, logo_url, official_site) VALUES ('BONICI', 'Services', 'Entreprise spécialisée dans la restauration rapide et les produits locaux.', 'assets/images/partners/bonici.png', 'https://bonici.africa/');
INSERT INTO entreprise (name, secteur, description, logo_url, official_site) VALUES ('TRFS', 'Services', 'Référence dans le transport routier et la logistique au Togo.', 'assets/images/partners/trfs.png', 'https://trfs.africa/');
INSERT INTO entreprise (name, secteur, description, logo_url, official_site) VALUES ('@TOGO', 'Services', 'Entreprise innovante spécialisée dans les solutions digitales et la fintech.', 'assets/images/partners/attogo.png', 'https://arobase.tg/');

-- ============= INDUSTRIE (3) =============
INSERT INTO entreprise (name, secteur, description, logo_url, official_site) VALUES ('DIWA INDUSTRIES', 'Industrie', 'Spécialiste de l’emballage industriel et du stockage énergétique.', 'assets/images/partners/diwa-indus.png', 'https://diwaindustries.tg/');
INSERT INTO entreprise (name, secteur, description, logo_url, official_site) VALUES ('JCEMGROUP TOGO', 'Industrie', 'Expert en béton prêt à l’emploi et solutions BTP modernes.', 'assets/images/partners/jcem.png', 'https://jcem.tg/');
INSERT INTO entreprise (name, secteur, description, logo_url, official_site) VALUES ('DABA', 'Industrie', 'Entreprise agro-industrielle spécialisée dans la transformation de produits d’élevage.', 'assets/images/partners/daba.png', 'https://daba.tg/');

-- Insertion des projets
INSERT INTO projet (title, description, image_url) VALUES ('Centrale Solaire Blitta', 'Financement et conseil stratégique pour l''extension de la centrale.', 'assets/projet1.jpg');
INSERT INTO projet (title, description, image_url) VALUES ('Complexe Industriel Kara', 'Assistance technique pour la mise en place d''une unité de transformation.', 'assets/projet2.jpg');
INSERT INTO projet (title, description, image_url) VALUES ('Pont de l''Émergence', 'Ingénierie financière pour un projet d''infrastructure majeure.', 'assets/projet3.jpg');

-- Insertion de l'utilisateur admin par défaut (password: admin123)
-- Hash BCrypt valide pour "admin123" : admin123 -> $2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.TVuHOnu
INSERT INTO users (email, password, role)
VALUES ('admin@oseor.tg', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.TVuHOnu', 'ADMIN')
ON CONFLICT (email) DO UPDATE SET password = EXCLUDED.password;
