# Employee Management System

## Module 1 · Lab 1

### Spring Boot, Starter và Auto-Configuration

- **Spring Boot** giúp khởi động ứng dụng Spring với cấu hình mặc định và máy chủ nhúng.
- **Starter** gom các dependency cho một nhóm chức năng. Project dùng `spring-boot-starter-webmvc` để xây dựng REST API bằng Spring MVC với Tomcat nhúng.
- **Auto-Configuration** tự cấu hình các thành phần dựa trên dependency và các thiết lập của ứng dụng. Trong lab này, `@SpringBootApplication` bật cơ chế đó để Spring Boot cấu hình Spring MVC và Tomcat.

### Spring Initializr và cấu trúc project

Project `employee-management` được tạo bằng Spring Initializr với Maven, Java, Spring Boot 4.2.0 và Spring Web. Project hiện dùng JDK 25 (LTS).

- `pom.xml` khai báo phiên bản Java, dependency và plugin Maven.
- `src/main/java/com/example/employeemanagement/` chứa `EmployeeManagementApplication.java` để khởi động ứng dụng và `HelloController.java` để xử lý `GET /hello`.
- `src/main/resources/application.properties` chứa cấu hình ứng dụng.
- `src/test/java/` chứa bài kiểm thử khởi động Spring context.

### Chạy bằng Docker

Cần Docker Engine và Docker Compose. Nếu dùng **Rancher Desktop**, chọn engine **Moby (dockerd)**, tắt Kubernetes nếu chỉ chạy lab này và đợi Rancher khởi động. Kiểm tra `docker compose version` trong terminal.

Sau khi clone repo, chạy lệnh sau từ thư mục gốc:

```sh
docker compose up --build
```

Khi ứng dụng khởi động, mở một terminal khác và gọi API:

```sh
curl -i http://localhost:8080/hello
```

API `GET /hello` trả về HTTP `200 OK` với nội dung `Hello, World!`.

Để dừng, nhấn `Ctrl+C` trong terminal đang chạy Compose. Để dọn container, chạy `docker compose down`.

### Chạy trực tiếp bằng Maven

Khởi động PostgreSQL bằng `docker compose up -d --wait db` trước khi chạy Maven.
Nếu máy có nhiều JDK, hãy trỏ `JAVA_HOME` đến JDK 25 trước khi chạy:

```sh
./mvnw spring-boot:run
```

## Module 2 · Custom Bean & IoC

- **Bean** là đối tượng do Spring quản lý. **IoC Container** tạo bean và cung cấp các dependency mà bean cần.
- **`@Component`** đánh dấu thành phần tổng quát cho component scan. **`@Service`** dùng cho lớp xử lý nghiệp vụ, còn **`@Repository`** dùng cho lớp truy xuất dữ liệu.
- **`@Bean`** trên một phương thức trong lớp **`@Configuration`** đăng ký đối tượng mà phương thức trả về. Lab dùng cách này để đăng ký `Clock.systemUTC()`.
- **Constructor injection** khai báo các dependency bắt buộc trong constructor. Spring tự inject khi lớp chỉ có một constructor, nên có thể bỏ `@Autowired` trong trường hợp này.

`EmployeeCodeController` nhận `UtilityService`, và service nhận bean `Clock` để lấy ngày UTC khi tạo mã. Sau khi chạy ứng dụng, thử:

```sh
curl -i -X POST http://localhost:8080/employee-codes
```

API trả HTTP `200 OK` và mã dạng `EMP-yyyyMMdd-<UUID>`. API chỉ sinh mã, chưa lưu nhân viên.

## Module 3 · REST API cơ bản

`@RestController` trả dữ liệu JSON. `@RequestMapping("/employees")` đặt đường dẫn chung cho các phương thức dùng `@GetMapping` và `@PostMapping`.

- `GET /employees` trả danh sách nhân viên. Tham số `?name=an` dùng `@RequestParam` để lọc theo một phần tên, không phân biệt hoa thường.
- `GET /employees/{code}` dùng `@PathVariable` để lấy mã nhân viên. `ResponseEntity` trả `200 OK` khi tìm thấy hoặc `404 Not Found` khi mã chưa tồn tại.
- `POST /employees` dùng `@RequestBody` để đọc JSON có `name` và `email`. API sinh mã, lưu nhân viên và dùng `ResponseEntity` trả `201 Created` kèm header `Location` trỏ đến nhân viên vừa tạo. Tên hoặc email trống trả `400 Bad Request`.

Trong Lab 3, dữ liệu nằm trong bộ nhớ. Từ Lab 4, các API này lưu dữ liệu vào PostgreSQL. Sau khi chạy ứng dụng, thử tạo và đọc danh sách:

```sh
curl -i http://localhost:8080/employees \
  -H 'Content-Type: application/json' \
  -d '{"name":"Nguyen An","email":"an@example.com"}'
curl -i 'http://localhost:8080/employees?name=an'
```

Dùng URL trong header `Location` của phản hồi tạo để lấy thông tin nhân viên theo mã.

## Module 4 · Spring Data JPA và PostgreSQL

`docker compose up --build` khởi động cả ứng dụng và PostgreSQL. Compose lưu dữ liệu trong volume `postgres-data`. Khi chạy trực tiếp bằng Maven, ứng dụng kết nối PostgreSQL ở `localhost:5433`. Có thể cấu hình kết nối bằng `DB_URL`, `DB_USER` và `DB_PASSWORD`.

`schema.sql` tạo hai bảng `employee` và `department`. Khóa ngoại `employee.department_id` ánh xạ qua `@ManyToOne`, nên nhiều nhân viên có thể thuộc cùng một phòng ban. `data.sql` tạo sẵn ba phòng ban. Hai repository kế thừa `JpaRepository`. Hibernate kiểm tra schema khi khởi động.

| API | Kết quả |
| --- | --- |
| `GET /departments` | Liệt kê phòng ban và ID để dùng trong request. |
| `POST /employees` | Tạo nhân viên từ `name`, `email` và `departmentId` tùy chọn. Trả `201` kèm `Location`. |
| `GET /employees/{code}` | Xem nhân viên theo mã. |
| `GET /employees?name=an&department=eng` | Lọc theo một phần tên nhân viên, tên phòng ban hoặc cả hai. |
| `PUT /employees/{code}` | Cập nhật toàn bộ thông tin từ cùng cấu trúc JSON như POST. Bỏ qua `departmentId` hoặc gửi `null` để gỡ phòng ban. |
| `DELETE /employees/{code}` | Xóa nhân viên và trả `204`. |

Lấy ID phòng ban trước, rồi thay `1` trong ví dụ bằng ID tìm được:

```sh
curl http://localhost:8080/departments
curl -i http://localhost:8080/employees \
  -H 'Content-Type: application/json' \
  -d '{"name":"Nguyen An","email":"an@example.com","departmentId":1}'
curl 'http://localhost:8080/employees?department=engineering'
```

## Module 5 · Validation và xử lý lỗi

`POST /employees` và `PUT /employees/{code}` kiểm tra dữ liệu bằng Bean Validation. `@NotNull` kiểm tra có giá trị. Lab dùng `@NotBlank` để kiểm tra cả giá trị thiếu lẫn chuỗi trắng, `@Size` để giới hạn tên và email ở 255 ký tự, và `@Email` để kiểm tra định dạng email.

`@Valid` kích hoạt validation và `BindingResult` chứa các lỗi theo trường. `@ControllerAdvice` trả phản hồi lỗi theo dạng Problem Details (`application/problem+json`).

- `400 Bad Request` với dữ liệu không hợp lệ. Phản hồi validation có mảng `errors` gồm `field` và `message`.
- `400 Bad Request` với JSON sai cú pháp, thiếu body hoặc sai kiểu dữ liệu. Trường `detail` mô tả định dạng cần gửi.
- `404 Not Found` với mã nhân viên không tồn tại khi xem, cập nhật bằng dữ liệu hợp lệ hoặc xóa.

```sh
curl -i http://localhost:8080/employees \
  -H 'Content-Type: application/json' \
  -d '{"name":" ","email":"invalid-email"}'
curl -i http://localhost:8080/employees/unknown-code
```
