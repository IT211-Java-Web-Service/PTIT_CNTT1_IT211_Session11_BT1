
# Phân tích lỗi logic ShippingFeeCalculator

## 1. Lỗi với cân nặng số lẻ

Code hiện tại dùng:

```java
Math.floor(weightKg - 1)
```

=> làm tròn xuống gây sai logic nghiệp vụ.

Cách sửa đúng:

```java
Math.ceil(weightKg - 1)
```

## 2. Lỗi tại ngưỡng 50km

49km có phí lớn hơn 50km.

Nguyên nhân là toàn bộ đơn giá bị đổi sang 4000/km.

Cách sửa đúng:

- 10 -> 50km: 5000/km
- phần vượt 50km: 4000/km
