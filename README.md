# Chương Thi

Ứng dụng tình yêu cho hai người: đếm ngày yêu, lịch âm dương và giờ hoàng đạo, theo dõi chu kỳ, nhắc nhở ngày đặc biệt, gợi ý hằng ngày, tử vi và thần số học. Ghép đôi Android ↔ iPhone bằng mã 10 ký tự, đồng bộ tức thì qua Firebase:

- Cô ấy tự đánh dấu kỳ kinh, anh nhận thông báo
- Tâm trạng hôm nay
- Nhật ký chung, thả tim
- Điều ước của em
- Nút "Nhớ em / Nhớ anh"
- Kế hoạch hẹn hò

## Cấu trúc

- `web/` – bản web (PWA), dùng chung cho GitHub Pages và app Android
- `app/` – app Android (WebView + thông báo nhắc nhở)
- `firestore.rules` – quy tắc bảo mật Firestore
- `.github/workflows/build-apk.yml` – mỗi lần đẩy code: build APK, đăng web lên GitHub Pages (kèm `ChuongThi.apk`)

## Cài đặt

- **iPhone:** mở trang GitHub Pages bằng Safari → Chia sẻ → Thêm vào MH chính.
- **Android:** mở trang GitHub Pages → "Tải app Android Chương Thi (APK)", hoặc tải `ChuongThi-apk` trong tab Actions.

Âm lịch tính theo thuật toán của Hồ Ngọc Đức (amlich).
