# Course Catalog API - Testing Guide

## 📋 Test Scenarios Overview

This document provides comprehensive testing scenarios for all API endpoints.

---

## 🚀 Prerequisites

1. **Database Configuration**
   - Ensure MySQL is running
   - Database `course_catalog_db` is created
   - Credentials are correctly set in `application.properties`

2. **Application Running**
   - Start the Spring Boot application
   - Verify it's running on `http://localhost:8080`

3. **Postman Setup**
   - Import collection: `Coursecatalog_API.postman_collection.json`
   - Set environment variable `base_url` = `http://localhost:8080`

---

## ✅ Test Cases

### Group 1: Course Creation & Validation

#### Test Case 1.1: POST Create Course (Success)
- **Endpoint**: `POST /api/courses`
- **Request Body**:
  ```json
  {
    "name": "Lập trình Spring Boot nâng cao",
    "description": "Xây dựng REST API, bảo mật, upload file",
    "price": 299.0
  }
  ```
- **Expected Result**: 
  - Status: `201 Created`
  - Response includes `id`, `name`, `description`, `price`, `imageUrl` (null)
- **Test Steps**:
  1. Open Postman
  2. SELECT POST method
  3. Enter URL: `http://localhost:8080/api/courses`
  4. Select Body > raw > JSON
  5. Copy request body
  6. Click Send
  7. Verify status code is 201
  8. Verify response has all fields

#### Test Case 1.2: POST Create Course (Missing Name)
- **Endpoint**: `POST /api/courses`
- **Request Body**:
  ```json
  {
    "description": "Test course without name",
    "price": 199.0
  }
  ```
- **Expected Result**: 
  - Status: `400 Bad Request`
  - Error message: "Name is required"
- **Validation**: Name field is mandatory

#### Test Case 1.3: POST Create Course (Negative Price)
- **Endpoint**: `POST /api/courses`
- **Request Body**:
  ```json
  {
    "name": "Invalid Course",
    "description": "Course with negative price",
    "price": -50.0
  }
  ```
- **Expected Result**: 
  - Status: `400 Bad Request`
  - Error message: "Price must be greater than 0"
- **Validation**: Price must be positive

#### Test Case 1.4: POST Create Course (Zero Price)
- **Endpoint**: `POST /api/courses`
- **Request Body**:
  ```json
  {
    "name": "Free Course",
    "description": "Free course",
    "price": 0
  }
  ```
- **Expected Result**: 
  - Status: `400 Bad Request`
  - Error message: "Price must be greater than 0"
- **Validation**: Price must be greater than zero

---

### Group 2: Course Retrieval & Pagination

#### Test Case 2.1: GET All Courses (Default Pagination)
- **Endpoint**: `GET /api/courses?page=0&size=5&sort=id,asc`
- **Expected Result**: 
  - Status: `200 OK`
  - Response is a Page object with content array
  - Contains pagination info (totalElements, totalPages, etc.)
- **Validation**: Data is properly paginated

#### Test Case 2.2: GET All Courses (Sort by Price DESC)
- **Endpoint**: `GET /api/courses?page=0&size=5&sort=price,desc`
- **Expected Result**: 
  - Status: `200 OK`
  - Courses are sorted by price in descending order
- **Validation**: Sorting works correctly

#### Test Case 2.3: GET All Courses (Sort by Name ASC)
- **Endpoint**: `GET /api/courses?page=0&size=5&sort=name,asc`
- **Expected Result**: 
  - Status: `200 OK`
  - Courses are sorted by name alphabetically
- **Validation**: Sorting by different fields works

#### Test Case 2.4: GET All Courses (Page 2)
- **Endpoint**: `GET /api/courses?page=1&size=5&sort=id,asc`
- **Expected Result**: 
  - Status: `200 OK`
  - Second page of results returned
- **Validation**: Pagination offset works correctly

#### Test Case 2.5: GET Course by ID (Success)
- **Endpoint**: `GET /api/courses/1`
- **Expected Result**: 
  - Status: `200 OK`
  - Returns single course with all fields
- **Test Steps**:
  1. Create a course first (get ID from response)
  2. Use that ID in GET request
  3. Verify all course data is returned

#### Test Case 2.6: GET Course by ID (Not Found)
- **Endpoint**: `GET /api/courses/999`
- **Expected Result**: 
  - Status: `404 Not Found`
  - Error message: "Course not found with id: 999"
- **Validation**: Proper error handling for non-existent courses

---

### Group 3: Course Updates

#### Test Case 3.1: PUT Update Course (Complete)
- **Endpoint**: `PUT /api/courses/1`
- **Request Body**:
  ```json
  {
    "name": "React JS Mastery",
    "description": "Learn React from basics to advanced",
    "price": 249.0
  }
  ```
- **Expected Result**: 
  - Status: `200 OK`
  - All fields are updated
  - imageUrl remains unchanged
- **Validation**: Full update works correctly

#### Test Case 3.2: PUT Update Course (Not Found)
- **Endpoint**: `PUT /api/courses/999`
- **Request Body**:
  ```json
  {
    "name": "Test",
    "description": "Test",
    "price": 100.0
  }
  ```
- **Expected Result**: 
  - Status: `404 Not Found`
  - Error message returned
- **Validation**: Update non-existent course fails properly

#### Test Case 3.3: PATCH Update Price Only
- **Endpoint**: `PATCH /api/courses/1`
- **Request Body**:
  ```json
  {
    "price": 199.0
  }
  ```
- **Expected Result**: 
  - Status: `200 OK`
  - Only price is updated
  - Other fields remain unchanged
- **Validation**: Partial updates work correctly

#### Test Case 3.4: PATCH Update Name Only
- **Endpoint**: `PATCH /api/courses/1`
- **Request Body**:
  ```json
  {
    "name": "Advanced React Development"
  }
  ```
- **Expected Result**: 
  - Status: `200 OK`
  - Only name is updated
- **Validation**: Can update individual fields

#### Test Case 3.5: PATCH Update Description Only
- **Endpoint**: `PATCH /api/courses/1`
- **Request Body**:
  ```json
  {
    "description": "New comprehensive description"
  }
  ```
- **Expected Result**: 
  - Status: `200 OK`
  - Only description is updated

#### Test Case 3.6: PATCH Update Multiple Fields
- **Endpoint**: `PATCH /api/courses/1`
- **Request Body**:
  ```json
  {
    "name": "Updated Name",
    "price": 299.0
  }
  ```
- **Expected Result**: 
  - Status: `200 OK`
  - Multiple fields updated in one request

#### Test Case 3.7: PATCH Update Course (Not Found)
- **Endpoint**: `PATCH /api/courses/999`
- **Request Body**:
  ```json
  {
    "price": 99.0
  }
  ```
- **Expected Result**: 
  - Status: `404 Not Found`

---

### Group 4: Course Deletion

#### Test Case 4.1: DELETE Course (Success)
- **Endpoint**: `DELETE /api/courses/1`
- **Expected Result**: 
  - Status: `204 No Content`
  - No response body
- **Validation**: Course is deleted from database

#### Test Case 4.2: DELETE Course (Not Found)
- **Endpoint**: `DELETE /api/courses/999`
- **Expected Result**: 
  - Status: `404 Not Found`
  - Error message returned

#### Test Case 4.3: DELETE Course (With Image)
- **Setup**: 
  - Create a course
  - Upload an image to it
- **Endpoint**: `DELETE /api/courses/{id}`
- **Expected Result**: 
  - Status: `204 No Content`
  - Course is deleted
  - Image file is also deleted from disk

---

### Group 5: Image Upload & Management

#### Test Case 5.1: POST Upload Image (Success)
- **Endpoint**: `POST /api/courses/1/upload`
- **Setup**:
  - Use form-data
  - Key: `file`
  - Select an image file (JPG or PNG, < 5MB)
- **Expected Result**: 
  - Status: `200 OK`
  - Response includes course with `imageUrl` populated
  - File is saved to `uploads/` directory
- **Test Steps**:
  1. Create a course first
  2. Get Postman to POST method
  3. Navigate to Body tab
  4. Select "form-data"
  5. Add key "file" with type "File"
  6. Upload an image
  7. Click Send
  8. Verify imageUrl in response

#### Test Case 5.2: POST Upload Image (Replace Old Image)
- **Setup**: 
  - Course already has an image
- **Endpoint**: `POST /api/courses/1/upload`
- **File**: Select a different image
- **Expected Result**: 
  - Status: `200 OK`
  - Old image file is deleted
  - New imageUrl is returned
- **Validation**: Old files are cleaned up

#### Test Case 5.3: POST Upload Image (File Too Large)
- **Endpoint**: `POST /api/courses/1/upload`
- **File**: Image larger than 5MB
- **Expected Result**: 
  - Status: `400 Bad Request`
  - Error message: "File size exceeds maximum allowed size (5MB)"
- **Validation**: File size validation works

#### Test Case 5.4: POST Upload Image (Invalid File Type)
- **Endpoint**: `POST /api/courses/1/upload`
- **File**: PDF or text file (not an image)
- **Expected Result**: 
  - Status: `400 Bad Request`
  - Error message: "Invalid file type"
- **Validation**: File type validation works

#### Test Case 5.5: POST Upload Image (Empty File)
- **Endpoint**: `POST /api/courses/1/upload`
- **File**: Empty file
- **Expected Result**: 
  - Status: `400 Bad Request`
  - Error message: "File is empty"

#### Test Case 5.6: POST Upload Image (Course Not Found)
- **Endpoint**: `POST /api/courses/999/upload`
- **File**: Valid image file
- **Expected Result**: 
  - Status: `404 Not Found`
  - Error message: "Course not found"

#### Test Case 5.7: DELETE Image (Success)
- **Setup**: 
  - Course has an image
- **Endpoint**: `DELETE /api/courses/1/image`
- **Expected Result**: 
  - Status: `204 No Content`
  - Image file is deleted from disk
  - Course's imageUrl is set to null

#### Test Case 5.8: DELETE Image (Course Has No Image)
- **Setup**: 
  - Course doesn't have an image (imageUrl is null)
- **Endpoint**: `DELETE /api/courses/1/image`
- **Expected Result**: 
  - Status: `404 Not Found`
  - Error message: "Course does not have image"

#### Test Case 5.9: DELETE Image (Course Not Found)
- **Endpoint**: `DELETE /api/courses/999/image`
- **Expected Result**: 
  - Status: `404 Not Found`

---

## 📊 Test Execution Summary

### Total Test Cases: 30+

| Group | Description | Count | Status |
|-------|-------------|-------|--------|
| 1 | Creation & Validation | 4 | ✓ |
| 2 | Retrieval & Pagination | 6 | ✓ |
| 3 | Course Updates | 7 | ✓ |
| 4 | Course Deletion | 3 | ✓ |
| 5 | Image Management | 9 | ✓ |

---

## 🔍 Verification Checklist

After running all tests, verify:

- [ ] ✅ All 201 responses have correct data
- [ ] ✅ All 200 responses have correct data
- [ ] ✅ All 204 responses have no body
- [ ] ✅ All 400 responses have proper error messages
- [ ] ✅ All 404 responses have proper error messages
- [ ] ✅ Pagination works with various page sizes
- [ ] ✅ Sorting works by all fields
- [ ] ✅ Images are saved to disk
- [ ] ✅ Images are deleted from disk
- [ ] ✅ Old images are replaced correctly
- [ ] ✅ File type validation works
- [ ] ✅ File size validation works

---

## 🛠 Database Verification

After successful tests, verify in MySQL:

```sql
-- Check all courses
SELECT * FROM courses;

-- Check course count
SELECT COUNT(*) FROM courses;

-- Check courses with images
SELECT id, name, price, image_url FROM courses WHERE image_url IS NOT NULL;

-- Check courses without images
SELECT id, name, price FROM courses WHERE image_url IS NULL;
```

---

## 📁 File System Verification

Check the `uploads/` directory:

```bash
# Windows PowerShell
Get-ChildItem -Path ./uploads

# Linux/Mac
ls -la ./uploads/
```

Verify:
- ✅ Image files are created with UUID naming
- ✅ Old images are deleted when replaced
- ✅ Images exist for courses with imageUrl
- ✅ No orphaned image files exist

---

## 🚨 Common Issues & Solutions

### Issue 1: Database Connection Failed
- **Solution**: Check MySQL is running, verify credentials in application.properties

### Issue 2: File Upload Directory Not Found
- **Solution**: Ensure `uploads/` directory exists or is created on first upload

### Issue 3: 500 Internal Server Error
- **Solution**: Check console logs, verify dependencies are properly installed

### Issue 4: 403 Forbidden on CORS Requests
- **Solution**: WebConfig CORS settings should allow requests from your client

### Issue 5: Image Not Uploading
- **Solution**: Check file size and type, verify multipart form-data is used

---

## 📝 Notes

- All timestamps use server time
- Image filenames are UUIDs to prevent conflicts
- Soft-deleted courses should purge images
- Unused images should be cleaned periodically
- All validations happen at service/controller layer

---

**Test Document Version**: 1.0  
**Last Updated**: May 2026  
**Status**: Ready for Testing

