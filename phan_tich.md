Phần 1:
Định nghĩa Input/Output. Tại sao dùng Custom Annotation để đánh dấu hàm cần bảo mật lại tối ưu hơn việc dùng Pointcut
quét theo tên hàm thông thường?
Trả lời :

1. Input: Mã OTP (String otp) do khách hàng nhập và gửi lên qua các hàm giao dịch (withdraw, transfer)
   .Output : >
2.
    * Nếu OTP đúng/hợp lệcho phép tiếp tục thực hiện giao dịch.Nếu OTP trống, null hoặc saithì ngắt luồng ngay lập tức
      và ném lỗi/thông báo thất bại

3.Khi dùng Custom Annotation, bất kỳ lập trình viên nào tạo ra hàm mới chỉ cần gọi  @RequiresOTP lên đầu hàm đó
Mình sẽ biết được  hàm nào không mà không cần đi cấu hình lại file Aspect
