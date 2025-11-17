-- Script de test pour vérifier la correction de la séquence users
-- Ce script peut être exécuté dans PostgreSQL pour tester la solution

-- 1. Vérifier quelles séquences existent
SELECT sequence_name 
FROM information_schema.sequences 
WHERE sequence_name LIKE '%users%' OR sequence_name LIKE '%students%';

-- 2. Vérifier l'ID maximum actuel dans la table users
SELECT MAX(id) as max_user_id FROM users;

-- 3. Vérifier l'état des séquences
SELECT 
    sequence_name,
    last_value,
    is_called
FROM information_schema.sequences 
WHERE sequence_name IN ('users_seq', 'users_id_seq', 'students_seq', 'students_id_seq');

-- 4. Test de reset de séquence (à adapter selon la séquence trouvée)
-- SELECT setval('users_id_seq', COALESCE((SELECT MAX(id) FROM users), 0) + 1, false);
-- ou
-- SELECT setval('users_seq', COALESCE((SELECT MAX(id) FROM users), 0) + 1, false);