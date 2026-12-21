# CineMatch — Person 2: Business layer

## Included
- Six services matching the class diagram.
- Repository interfaces used by those services.
- Shared business validation and exception.
- Password helper.
- A simple user-based collaborative-filtering engine.
- Integration notes.

## Important integration assumptions

This is an overlay for the initial CineMatch skeleton. It does not replace the entity, DAO, persistence, controller or filter folders.

The services expect the entity classes to expose these methods:

### Utilisateur
`getId()`, `getNom()`, `setNom(String)`, `getEmail()`, `setEmail(String)`,
`getMotDePasseHash()`, `setMotDePasseHash(String)`, `getDateInscription()`,
`setDateInscription(LocalDate)`, `getRole()`, `setRole(Role)`, `isActif()`,
`setActif(boolean)`.

### Film
`getId()`, `getTitre()`, `getAnneeSortie()`, `getDuree()`.

### Genre
`getNom()`.

### Evaluation
`getId()`, `getUtilisateur()`, `setUtilisateur(Utilisateur)`,
`getFilm()`, `setFilm(Film)`, `getNote()`, `setNote(double)`,
`setCommentaire(String)`, `setDateEvaluation(LocalDateTime)`.

### Recommandation
`setUtilisateur(Utilisateur)`, `setFilm(Film)`, `setScorePredit(double)`,
`setDateGeneration(LocalDateTime)`, `setPosition(int)`.

If Salma's entity attributes or method names differ, adjust the service calls to her actual names rather than changing her entity model without agreement.

## Repository contract
The interfaces in this package are the methods required by Person 2. Salma's DAO classes must implement these interfaces and provide the same method signatures. Do not create a second set of repository interfaces during merge.

## Role and access rules
- Public registration creates a USER account only.
- Catalogue consultation/search is public.
- Evaluation and personal recommendations require an active USER.
- User can only modify/delete their own evaluation.
- Film/genre management, user management, moderation and statistics require ADMIN.
- Admin does not automatically receive personal USER use cases unless the use-case diagram is updated.

The web/controller layer must also protect routes. Service checks are an additional business-layer protection, not a replacement for servlet filters/session checks.

## Password note
`PasswordUtil` uses salted SHA-256 to keep this first version dependency-free and easy to understand. SHA-256 alone is not a suitable password-storage algorithm for a production application. Before deployment, replace it with PBKDF2, bcrypt or Argon2. Do not mix password formats: the same helper must be used for registration and login.

## Recommendation algorithm note
The engine uses cosine similarity over co-rated films and a weighted average of ratings. This is an educational baseline, not a production recommender. It returns 0 when there is not enough positive similarity data. The current class diagram does not specify a cold-start strategy.

## Build/integration
The original skeleton has placeholder entity and repository classes. This package will not compile until those classes are implemented with compatible methods and the repository interfaces are connected to DAO implementations.

After merging:
1. Ensure repository interfaces are interfaces, not placeholder classes.
2. Make each `*DAOImpl` implement the matching interface.
3. Confirm entity getters/setters match the assumptions above.
4. Add a service wiring/configuration class or construct services in the web layer.
5. Run `mvn test` and resolve any integration mismatches.

No controller, JSP, DAO implementation or entity implementation is included here because those belong to the web/data-layer work.
