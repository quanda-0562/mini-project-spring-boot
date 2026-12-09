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

Dữ liệu nằm trong bộ nhớ và sẽ mất khi ứng dụng khởi động lại. Sau khi chạy ứng dụng, thử tạo và đọc danh sách:

```sh
curl -i http://localhost:8080/employees \
  -H 'Content-Type: application/json' \
  -d '{"name":"Nguyen An","email":"an@example.com"}'
curl -i 'http://localhost:8080/employees?name=an'
```

Dùng URL trong header `Location` của phản hồi tạo để lấy thông tin nhân viên theo mã.
