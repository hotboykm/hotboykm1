# Nút Home Ảo (Android)

Ứng dụng Android siêu nhẹ (~50KB) tạo một nút tròn nổi trên màn hình. Chạm 1 lần để trở về Màn hình chính (Home), nhấn giữ và kéo để di chuyển vị trí.

## Cách 1: Xuất file `.apk` online miễn phí (Không cần cài Android Studio, làm ngay trên trình duyệt)
Dự án đã tích hợp sẵn **GitHub Actions** tự động đóng gói file `.apk`:
1. Đăng nhập vào [GitHub.com](https://github.com) và nhấn **New repository** (Tạo kho lưu trữ mới).
2. Giải nén toàn bộ thư mục dự án này (bao gồm cả thư mục ẩn `.github`) và tải lên (Upload files) vào repository vừa tạo, nhấn **Commit changes**.
3. Chuyển sang tab **Actions** trên GitHub, đợi khoảng 1–2 phút cho tiến trình **Build NutHomeAo APK** chạy xong (hiện dấu tích xanh).
4. Bấm vào tiến trình đó, kéo xuống mục **Artifacts** và tải **`NutHomeAo-APK`** về máy -> giải nén ra file `app-debug.apk` và cài vào điện thoại.

## Cách 2: Đóng gói bằng Android Studio trên máy tính
1. Mở **Android Studio** -> chọn **Open** -> trỏ tới thư mục giải nén của dự án này.
2. Đợi Gradle đồng bộ xong, vào menu **Build** -> **Build Bundle(s) / APK(s)** -> **Build APK(s)**.
3. Lấy file APK tại `app/build/outputs/apk/debug/app-debug.apk` chép sang điện thoại để cài đặt.
