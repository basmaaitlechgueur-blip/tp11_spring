# TP 11 – Authentification JDBC / JPA avec Spring Security

> Cours : Développement JakartaEE – Spring Boot  


---

## Objectif

Remplacer l'authentification en mémoire (`InMemoryUserDetailsManager`) par une authentification persistante basée sur **MySQL + JPA**, avec hachage des mots de passe via **BCrypt**.

---

## Stack technique

| Technologie | Rôle |
|---|---|
| Spring Boot 3.x | Framework principal |
| Spring Security | Gestion de l'authentification et des autorisations |
| Spring Data JPA | Accès base de données via les entités |
| MySQL | Base de données relationnelle |
| Thymeleaf | Moteur de templates (vues HTML) |
| Lombok | Réduction du code boilerplate |
| BCrypt | Hachage sécurisé des mots de passe |

---

## Structure du projet

```
src/main/
├── java/ma/fstg/security/
│   ├── config/
│   │   ├── SecurityConfig.java          # Règles d'accès, login/logout, BCrypt
│   │   └── DatabaseInitializer.java     # Insertion automatique des données au démarrage
│   ├── controllers/
│   │   └── HomeController.java          # Routes : /login, /home, /admin, /user
│   ├── entities/
│   │   ├── User.java                    # Entité utilisateur (@ManyToMany roles)
│   │   └── Role.java                    # Entité rôle (ROLE_ADMIN, ROLE_USER)
│   ├── repositories/
│   │   ├── UserRepository.java          # findByUsername()
│   │   └── RoleRepository.java          # findByName()
│   └── services/
│       └── CustomUserDetailsService.java  # Implémente UserDetailsService
└── resources/
    ├── templates/
    │   ├── login.html
    │   ├── home.html
    │   ├── admin.html
    │   └── user.html
    └── application.properties
```

---

## Configuration MySQL

Créer la base de données :

```sql
CREATE DATABASE security_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

`application.properties` :

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/security_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

---

## Comptes de test (insérés automatiquement au démarrage)

| Utilisateur | Mot de passe | Rôles | Accès |
|---|---|---|---|
| `admin` | `1234` | `ROLE_ADMIN`, `ROLE_USER` | `/home`, `/admin/**`, `/user/**` |
| `user` | `1111` | `ROLE_USER` | `/home`, `/user/**` |

> Les mots de passe sont stockés en base sous forme hachée BCrypt (commence par `$2a$`).

---

## Règles de sécurité

```java
.requestMatchers("/login", "/register").permitAll()
.requestMatchers("/admin/**").hasRole("ADMIN")
.requestMatchers("/user/**").hasAnyRole("USER", "ADMIN")
.anyRequest().authenticated()
```

---

## Lancer l'application

```bash
mvn spring-boot:run
```

Puis ouvrir : [http://localhost:8080/login](http://localhost:8080/login)

---
## Capture d'ecran
---
<img width="1920" height="950" alt="Screenshot (1134)" src="https://github.com/user-attachments/assets/9e46a99f-ca7d-4ade-bd34-314f3f161939" />
<img width="1920" height="947" alt="Screenshot (1136)" src="https://github.com/user-attachments/assets/cd01bc19-6cd3-4bc9-9ed1-7423fba2d9c5" />
<img width="1920" height="956" alt="Screenshot (1137)" src="https://github.com/user-attachments/assets/6182df15-87fe-40b2-943b-78a537d3e63f" />
<img width="1920" height="960" alt="Screenshot (1138)" src="https://github.com/user-attachments/assets/08555ce6-3166-4e9a-adce-0d705aca70ac" />
<img width="1920" height="947" alt="Screenshot (1139)" src="https://github.com/user-attachments/assets/f6fb5c20-70d1-40ad-973b-76fb112fb90f" />

---
## Auteur
---

AIT LECHGUEUR BASMA

