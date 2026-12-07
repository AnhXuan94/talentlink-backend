# ERD - TalentLink

Sơ đồ quan hệ giữa các bảng trong hệ thống (15 bảng).

```mermaid
erDiagram

    %% ===== NHÓM NGƯỜI DÙNG & HỒ SƠ =====
    USERS ||--|| PROFILES : "1-1: co ho so"
    USERS ||--o{ NOTIFICATIONS : "1-N: nhan thong bao"
    USERS ||--o{ PROFILE_VIEWS : "1-N: xem ho so (viewer)"

    PROFILES ||--o{ EDUCATIONS : "1-N: hoc van"
    PROFILES ||--o{ PROJECTS : "1-N: du an"
    PROFILES ||--o{ CERTIFICATES : "1-N: chung chi"
    PROFILES ||--o{ PROFILE_REVIEWS : "1-N: lich su duyet"
    PROFILES ||--o{ PROFILE_SKILLS : "1-N: co ky nang"
    SKILLS ||--o{ PROFILE_SKILLS : "1-N: duoc dung"

    %% ===== NHÓM TUYỂN DỤNG =====
    COMPANIES ||--o{ JOB_POSTS : "1-N: dang tin"
    COMPANIES ||--o{ SHORTLISTS : "1-N: danh sach rut gon"
    COMPANIES ||--o{ INTERVIEW_REQUESTS : "1-N: moi phong van"

    JOB_POSTS ||--o{ APPLICATIONS : "1-N: co don"
    PROFILES ||--o{ APPLICATIONS : "1-N: gui don"
    PROFILES ||--o{ SHORTLISTS : "1-N: duoc chon vao"
    APPLICATIONS ||--o| INTERVIEW_REQUESTS : "1-0..1: yeu cau PV"

    %% ===== LỊCH SỬ DUYỆT =====
    USERS ||--o{ PROFILE_REVIEWS : "1-N: admin duyet (admin_id)"

    %% ===== ĐỊNH NGHĨA CÁC BẢNG =====
    USERS {
        bigint id PK
        varchar username UK
        varchar email UK
        varchar password
        varchar role
        boolean is_active
        boolean is_locked
    }

    PROFILES {
        bigint id PK
        bigint user_id FK "UNIQUE"
        varchar major
        varchar university
        decimal gpa
    }

    EDUCATIONS {
        bigint id PK
        bigint profile_id FK
        varchar school_name
        varchar degree
        date start_date
        date end_date
    }

    SKILLS {
        bigint id PK
        varchar name UK
        varchar category
    }

    PROFILE_SKILLS {
        bigint profile_id PK "FK"
        bigint skill_id PK "FK"
        int level "1-5"
    }

    PROJECTS {
        bigint id PK
        bigint profile_id FK
        varchar name
        text description
        varchar technologies
    }

    CERTIFICATES {
        bigint id PK
        bigint profile_id FK
        varchar name
        varchar issuer
        date expiry_date
    }

    COMPANIES {
        bigint id PK
        varchar name
        varchar industry
        varchar company_size
        varchar website
    }

    JOB_POSTS {
        bigint id PK
        bigint company_id FK
        varchar title
        varchar job_type
        varchar status
        varchar location
    }

    APPLICATIONS {
        bigint id PK
        bigint job_post_id FK
        bigint profile_id FK
        varchar status
        text cover_letter
    }

    SHORTLISTS {
        bigint id PK
        bigint company_id FK
        bigint profile_id FK
        text notes
    }

    INTERVIEW_REQUESTS {
        bigint id PK
        bigint application_id FK
        bigint company_id FK
        datetime interview_date
        varchar interview_type
        varchar status
    }

    PROFILE_REVIEWS {
        bigint id PK
        bigint profile_id FK
        bigint admin_id FK
        varchar action
        text comment
    }

    NOTIFICATIONS {
        bigint id PK
        bigint user_id FK
        varchar title
        varchar type
        boolean is_read
    }

    PROFILE_VIEWS {
        bigint id PK
        bigint profile_id FK
        bigint viewer_id FK
        datetime viewed_at
    }
```

## Giải thích ký hiệu

- `||--||` = **1-1** (một-một)
- `||--o{` = **1-N** (một-nhiều, nhiều có thể bằng 0)
- `||--o|` = **1-0..1** (một-không hoặc một)
- `PK` = Primary Key, `FK` = Foreign Key, `UK` = Unique Key

## Khoá ngoại (Foreign Keys)

| Bảng | Cột FK | Tham chiếu tới | ON DELETE |
|---|---|---|---|
| profiles | user_id | users.id | CASCADE |
| educations | profile_id | profiles.id | CASCADE |
| profile_skills | profile_id, skill_id | profiles.id, skills.id | CASCADE |
| projects | profile_id | profiles.id | CASCADE |
| certificates | profile_id | profiles.id | CASCADE |
| job_posts | company_id | companies.id | CASCADE |
| applications | job_post_id, profile_id | job_posts.id, profiles.id | CASCADE |
| shortlists | company_id, profile_id | companies.id, profiles.id | CASCADE |
| interview_requests | application_id, company_id | applications.id, companies.id | CASCADE |
| profile_reviews | profile_id, admin_id | profiles.id, users.id | CASCADE |
| notifications | user_id | users.id | CASCADE |
| profile_views | profile_id, viewer_id | profiles.id, users.id | CASCADE |

## Index chính

- **UNIQUE**: users.username, users.email, profiles.user_id, skills.name, applications(job_post_id+profile_id), shortlists(company_id+profile_id)
- **INDEX**: users.role, profiles.major, profiles.university, job_posts.status, applications.status, notifications.is_read, profile_views.profile_id
- **FULLTEXT**: job_posts(title, description)