# Employee Management System

## Module 1 · Lab 1

Project `employee-management` dùng JDK 25 (LTS), Maven, Spring Boot 4.2.0 và Spring Web.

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
