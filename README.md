# Course Catalog RESTful API

## 📋 Project Description

Xây dựng hệ thống RESTful API quản lý khóa học (CourseCatalog) cho phép quản lý danh sách khóa học với các tính năng:

- Quản lý danh sách khóa học có phân trang và sắp xếp
- Thêm, sửa, xóa khóa học
- Xem chi tiết khóa học
- Cập nhật toàn bộ hoặc một phần dữ liệu khóa học
- Upload ảnh đại diện cho khóa học
- Xóa ảnh của khóa học
- Lưu dữ liệu trên MySQL thông qua Spring Data JPA

## 🛠 Technologies Used

- **Language**: Java 17+
- **Framework**: Spring Boot 3.3.0
- **Database**: MySQL 8.0
- **Build Tool**: Gradle
- **IDE**: IntelliJ IDEA
- **ORM**: Spring Data JPA / Hibernate
- **Validation**: Spring Validation
- **Utilities**: Lombok

## 📦 Project Structure

```
coursecatalog/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/coursecatalog/
│   │   │       ├── CoursecatalogApplication.java
│   │   │       ├── controller/
│   │   │       │   └── CourseController.java
│   │   │       ├── entity/
│   │   │       │   └── Course.java
│   │   │       ├── dto/
│   │   │       │   ├── request/
│   │   │       │   │   └── CourseRequestDTO.java
│   │   │       │   └── response/
│   │   │       │       └── CourseResponseDTO.java
│   │   │       ├── repository/
│   │   │       │   └── CourseRepository.java
│   │   │       ├── service/
│   │   │       │   ├── CourseService.java
│   │   │       │   ├── impl/
│   │   │       │   │   └── CourseServiceImpl.java
│   │   │       │   └── storage/
│   │   │       │       └── FileStorageService.java
│   │   │       ├── mapper/
│   │   │       │   └── CourseMapper.java
│   │   │       └── exception/
│   │   │           ├── GlobalExceptionHandler.java
│   │   │           └── ResourceNotFoundException.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── static/
│   │       └── templates/
│   └── test/
│       └── java/...
├── build.gradle
├── gradlew
├── gradlew.bat
└── HELP.md
```

## 🗄 Database Schema

### Course Entity

| Thuộc tính | Kiểu dữ liệu | Mô tả |
|-----------|-------------|-------|
| id | Long | Mã khóa học tự tăng (PK) |
| name | String | Tên khóa học (NOT NULL) |
| description | String | Mô tả chi tiết |
| price | Double | Giá khóa học (> 0) |
| imageUrl | String | Đường dẫn ảnh đại diện (nullable) |

## ⚙ Setup Instructions

### 1. Prerequisites

- Java 17 or higher
- MySQL 8.0+
- Git
- IntelliJ IDEA or any Java IDE

### 2. Clone Repository

```bash
git clone <repository-url>
cd coursecatalog
```

### 3. Database Setup

```sql
CREATE DATABASE course_catalog_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 4. Configure application.properties

Edit `src/main/resources/application.properties`:

```properties
spring.application.name=coursecatalog

# DATABASE
spring.datasource.url=jdbc:mysql://localhost:3306/course_catalog_db
spring.datasource.username=root
spring.datasource.password=your_password

# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# FILE UPLOAD
spring.servlet.multipart.max-file-size=5MB
spring.servlet.multipart.max-request-size=5MB
file.upload-dir=uploads

# SERVER
server.port=8080
```

### 5. Build and Run

#### Using Gradle

```bash
# Build
./gradlew build

# Run
./gradlew bootRun
```

#### Using IDE

- Open the project in IntelliJ IDEA
- Right-click on `CoursecatalogApplication.java`
- Select "Run"

The application will start at `http://localhost:8080`

## 📡 API Endpoints

### Course Management Endpoints

#### 1. Get All Courses (Pagination & Sorting)
```
GET /api/courses?page=0&size=5&sort=id,asc
```
**Response**: 200 OK
```json
{
  "content": [
    {
      "id": 1,
      "name": "Spring Boot Basics",
      "description": "Learn Spring Boot from scratch",
      "price": 199.0,
      "imageUrl": "uuid_image.jpg"
    }
  ],
  "pageable": {...},
  "totalElements": 10,
  "totalPages": 2
}
```

#### 2. Get Course by ID
```
GET /api/courses/{id}
```
**Response**: 200 OK or 404 Not Found

#### 3. Create Course
```
POST /api/courses
Content-Type: application/json

{
  "name": "Spring Boot Advanced",
  "description": "Advanced Spring Boot concepts",
  "price": 299.0
}
```
**Response**: 201 Created

#### 4. Update Course (Full)
```
PUT /api/courses/{id}
Content-Type: application/json

{
  "name": "React Mastery",
  "description": "Learn React",
  "price": 249.0
}
```
**Response**: 200 OK

#### 5. Partial Update Course
```
PATCH /api/courses/{id}
Content-Type: application/json

{
  "price": 199.0
}
```
**Response**: 200 OK

#### 6. Delete Course
```
DELETE /api/courses/{id}
```
**Response**: 204 No Content

#### 7. Upload Course Image
```
POST /api/courses/{id}/upload
Content-Type: multipart/form-data

Form Data:
- file: <image_file>
```
**Response**: 200 OK with updated course

#### 8. Delete Course Image
```
DELETE /api/courses/{id}/image
```
**Response**: 204 No Content

## ✅ Testing

### Using Postman

1. Import the provided Postman collection: `Coursecatalog_API.postman_collection.json`
2. Set the `base_url` variable to `http://localhost:8080`
3. Run all test cases

### Test Cases

#### Create Course
```bash
POST /api/courses
{
  "name": "Lập trình Spring Boot nâng cao",
  "description": "Xây dựng REST API, bảo mật, upload file",
  "price": 299.0
}
```

#### Get All with Sorting
```bash
GET /api/courses?page=0&size=5&sort=price,desc
```

#### Get Single Course
```bash
GET /api/courses/1
# Success: 200 OK
# Not Found: 404 Not Found
```

#### Patch Update
```bash
PATCH /api/courses/1
{
  "price": 249.0
}
```

#### Upload Image
```
POST /api/courses/1/upload
(form-data with file)
```

### Validation Tests

- ✅ Create without name → 400 Bad Request
- ✅ Create with negative price → 400 Bad Request
- ✅ Get non-existent course → 404 Not Found
- ✅ File size exceeds 5MB → 400 Bad Request
- ✅ Invalid file type (non-image) → 400 Bad Request
- ✅ Delete image from course without image → 404 Not Found

## 🔧 Configuration Details

### File Upload Configuration

- **Max file size**: 5MB
- **Max request size**: 5MB
- **Upload directory**: `./uploads`
- **Allowed file types**: image/jpeg, image/png, image/jpg
- **File naming**: UUID + original filename

### Pagination Configuration

- **Default page**: 0
- **Default size**: 5
- **Default sort**: id,asc
- **Sorting example**: `price,desc` or `name,asc`

### Exception Handling

The application includes comprehensive exception handling:

- `ResourceNotFoundException` (404)
- `ValidationException` (400) for invalid input
- `MaxUploadSizeExceededException` (400) for large files
- `RuntimeException` (400) for file-related errors

## 📝 Notes

- Images are stored in the `uploads/` directory with UUID-based naming
- Old images are automatically deleted when uploading new ones
- Database schema is automatically created/updated on application startup
- All endpoints return appropriate HTTP status codes
- Request validation is performed using Spring Validation

## 🚀 Deployment

For production deployment:

1. Change `spring.jpa.hibernate.ddl-auto` to `validate`
2. Configure database connection pooling
3. Enable HTTPS
4. Set appropriate file upload limits
5. Configure CORS if needed

## 📄 License

This project is for educational purposes.

## 👨‍💻 Author

Mini Project untuk mata kuliah Java Web Service

---

**Last Updated**: May 2026

