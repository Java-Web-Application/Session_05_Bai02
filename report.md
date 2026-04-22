1. Định nghĩa cấu trúc đối tượng Dish
    Đối tượng Dish được thiết kế để lưu trữ thông tin món ăn với các thuộc tính:
    - id: Mã định danh (Long/int).
    - name: Tên món ăn (String).
    - price: Giá tiền (Double/BigDecimal).
    - isAvailable: Trạng thái còn hàng (boolean)
2. Sơ đồ luồng dữ liệu (I/O Diagram)
    Dưới đây là mô tả luồng đi của dữ liệu từ khi có yêu cầu đến khi hiển thị:
    - Client (Browser): Gửi yêu cầu GET đến đường dẫn /bai2/dishes.
    - Controller: Tiếp nhận yêu cầu, gọi Service để lấy danh sách List<Dish>.
    - Model: Controller đẩy danh sách món ăn vào đối tượng Model với key là "dishes".
    - View (Thymeleaf): Nhận dữ liệu từ Model, lặp qua danh sách và kiểm tra điều kiện isAvailable để render HTML tương ứng.
    - Output: Trả về trang HTML hoàn chỉnh cho trình duyệt.