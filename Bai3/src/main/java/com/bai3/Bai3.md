1.Vai trò của HTTP Status Codes trong việc xây dựng API vững chắc
-HTTP Status Code giúp client biết chính xác:
+Request có thành công hay không
+Nếu lỗi thì lỗi loại gì
+Client nên xử lý tiếp như thế nào
-Một REST API tốt không chỉ trả dữ liệu mà còn phải trả status code đúng ngữ nghĩa.

2.Việc trả về null hoặc dữ liệu rỗng thay vì ResponseEntity với HttpStatus.NOT_FOUND khiến client 
khó xác định nguyên nhân lỗi, dễ gây xử lý sai logic hoặc phải tự kiểm tra dữ liệu phức tạp hơn.
Trong khi đó, sử dụng ResponseEntity giúp API phản hồi rõ ràng, nhất quán và dễ tích hợp.

3.Jackson Dataformat XML là cần thiết cho Content Negotiation với XML vì nó cho phép Spring Boot
tự động chuyển đổi (serialize) đối tượng Java sang XML khi client gửi Accept: application/xml, giúp 
API linh hoạt hơn và tương thích với nhiều hệ thống khác nhau.