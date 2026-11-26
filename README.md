TP3 – Persistance et validation : catalogue de produits

Nom : Rym Razgui


Description

Application Spring Boot qui gère un catalogue de produits dans une base H2 grâce à Spring Data JPA. Les données reçues sont validées et les erreurs renvoient un message clair en JSON. La base est en mémoire : elle est recréée à chaque démarrage.

Lancement
bash
./mvnw spring-boot:run

L'application démarre sur http://localhost:8083.
Console H2 : http://localhost:8083/h2-console (URL JDBC : jdbc:h2:mem:produitsdb, utilisateur sa, mot de passe vide).

Routes
Opération	Verbe et URL	Corps	Succès	Erreur
Lister / rechercher	GET /api/produits ou GET /api/produits?nom=Sty	aucun	200 + la liste (filtrée si nom)	—
Lire	GET /api/produits/{id}	aucun	200 + le produit	404
Créer	POST /api/produits	JSON du produit	201 + le produit créé	400 si validation échouée
Modifier	PUT /api/produits/{id}	JSON du produit	200 + le produit modifié	404 ; 400 si validation échouée
Supprimer	DELETE /api/produits/{id}	aucun	204 sans contenu	404
Règles de validation
Champ	Règle	Message d'erreur
nom	ne doit pas être vide (@NotBlank)	Le nom est obligatoire
prix	strictement positif (@Positive)	Le prix doit etre positif
stock	ne doit pas être négatif (@Min(0))	Le stock ne doit pas etre negatif

En cas d'erreur, GestionErreurs renvoie un 400 avec un JSON qui associe chaque champ invalide à son message, par exemple {"nom":"Le nom est obligatoire","prix":"Le prix doit etre positif"}.

Captures d'écran

Table PRODUIT dans la console H2 (SELECT * FROM PRODUIT) Console H2

Test 1 – GET /api/produits → 200 + les 3 produits de départ Test 1

Test 2 – GET /api/produits?nom=Sty → 200 + 1 produit (Stylo) Test 2

Test 3 – GET /api/produits/1 → 200 + le produit 1 Test 3

Test 4 – GET /api/produits/99 → 404 Test 4

Test 5 – POST /api/produits (Gomme) → 201 + id = 4 Test 5

Test 6 – POST /api/produits (nom vide, prix négatif) → 400 + messages d'erreur Test 6

Test 7 – PUT /api/produits/4 → 200 + produit modifié Test 7

Test 8 – DELETE /api/produits/4 → 204 Test 8

Pourquoi on n'écrit pas le code des méthodes du repository
ProduitRepository est une interface : Spring Data JPA génère l'implémentation au démarrage.
JpaRepository fournit déjà findAll, findById, save, deleteById, existsById, etc.
Pour une recherche personnalisée, le nom de la méthode suffit : findByNomContainingIgnoreCase est traduit en requête SQL (LIKE).
On écrit moins de code, donc moins de risques d'erreurs et de requêtes SQL à maintenir.
Le code reste lisible et indépendant de la base de données : on peut changer de base sans modifier le repository.