# Vai trò của HTTP Status Codes trong Robust API

HTTP Status Codes là ngôn ngữ chung giữa server và client để thông báo kết quả xử lý request.

## Nhóm mã

| Nhóm mã | Ý nghĩa | Ví dụ API |
|---|---|---|
| 2xx (Success) | Request thành công | 200 OK, 201 Created, 204 No Content |
| 4xx (Client Error) | Lỗi do client gửi request sai | 400 Bad Request, 404 Not Found |
| 5xx (Server Error) | Lỗi phía server | 500 Internal Server Error |

---

# Tác hại khi trả về `null` thay vì `404 Not Found`

## Cách sai (trả về `null`):

```java
@GetMapping("/{id}")
public Item getItem(@PathVariable Long id) {
    return itemService.findById(id); // trả về null nếu không tìm thấy
}

// Client nhận: HTTP 200 OK với body "null" hoặc rỗng
```

## Vấn đề gây ra:

1. Không phân biệt được "tìm thấy nhưng dữ liệu null" vs "không tìm thấy"

2. Client không thể xử lý lỗi đúng cách - vẫn nhận 200 OK nên nghĩ là thành công

3. Logging và monitoring sai lệch - không thống kê được số lượng request tìm kiếm thất bại

4. Gây nhầm lẫn khi client cache response 200 OK

---

# Tại sao cần Jackson Dataformat XML?

Spring Boot mặc định chỉ hỗ trợ JSON qua Jackson. Để hỗ trợ Content Negotiation (client chọn định dạng qua header `Accept`), cần:

1. Jackson Dataformat XML - cung cấp `XmlMapper` để serialize Java object ↔ XML

2. Spring Boot tự động đăng ký `HttpMessageConverter` cho XML khi thấy dependency này

3. Dựa vào header `Accept`:

```http
Accept: application/json
```

→ JSON response

```http
Accept: application/xml
```

→ XML response