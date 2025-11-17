# Demo Kafka Cluster Fault Tolerance with Spring Boot

Dự án này minh họa cách xây dựng hệ thống nhắn tin phân tán (Distributed Messaging System) sử dụng **Apache Kafka Cluster (3 Nodes)** kết hợp với **Spring Boot**. Mục tiêu chính là chứng minh khả năng chịu lỗi (Fault Tolerance) và tính sẵn sàng cao (High Availability) của Kafka khi một node trong cụm gặp sự cố.

## 🛠 Công nghệ sử dụng
* **Java 21**
* **Spring Boot 3.x** (Spring Kafka)
* **Docker & Docker Compose** (Zookeeper + 3 Kafka Brokers)
* **Gradle**

## 🚀 Kiến trúc hệ thống
* **Producer App:** Gửi dữ liệu sinh viên (JSON) thông qua REST API.
* **Kafka Cluster:** Gồm 3 Broker (`kafka-1`, `kafka-2`, `kafka-3`) với `ReplicationFactor = 3`.
* **Consumer App:** Lắng nghe và xử lý dữ liệu từ Kafka Topic.

---

## 🧪 Kịch bản kiểm thử (Test Scenarios)

### 1. Trao đổi dữ liệu trong điều kiện bình thường
Thực hiện gửi một request POST chứa thông tin sinh viên tới Producer App thông qua API.
* **Request:** `POST http://localhost:8080/api/students`
* **Body:** `{"id": "SV001", "name": "Nguyen Van A"}`

**Kết quả:** Producer gửi tin nhắn thành công vào Kafka Topic.
<img width="1413" height="951" alt="Screenshot 2025-11-17 114924" src="https://github.com/user-attachments/assets/c855962f-c202-498e-b4bf-775f4a0e9579" />

Consumer App lắng nghe và nhận được dữ liệu chính xác từ Kafka.
<img width="1884" height="337" alt="Screenshot 2025-11-17 115003" src="https://github.com/user-attachments/assets/81092551-3ba2-45e4-a836-e9cab48a6057" />

---

### 2. Kiểm thử khả năng chịu lỗi (Fault Tolerance)
Giả lập sự cố bằng cách tắt đột ngột **Node Kafka-2** (Node đang nắm giữ vai trò Leader của Partition).

**Thực hiện lệnh:** `docker stop kafka-2`
<img width="1746" height="137" alt="Screenshot 2025-11-17 115204" src="https://github.com/user-attachments/assets/9223cede-638b-4431-942a-17b7e6362917" />

---

### 3. Kết quả sau sự cố (Failover Success)
Sau khi `kafka-2` bị tắt, hệ thống Kafka tự động kích hoạt cơ chế bầu chọn Leader mới (Leader Election).

**Kiểm tra trạng thái Topic:**
* **Leader mới:** Đã chuyển từ `2` sang `3` (hoặc `1`) cho các Partition bị ảnh hưởng.
* **ISR (In-Sync Replicas):** Danh sách các node hoạt động chỉ còn `3,1` (Node 2 đã bị loại bỏ).
* **Hệ thống:** Vẫn tiếp tục nhận và gửi tin nhắn bình thường mà không bị gián đoạn.

<img width="1693" height="141" alt="Screenshot 2025-11-17 115100" src="https://github.com/user-attachments/assets/ba2431ed-3161-4090-a589-57d3787294bd" />

### ✅ Kết luận
Hệ thống đã chứng minh được tính sẵn sàng cao. Khi một Broker gặp sự cố, Cluster tự động chuyển quyền Leader sang Broker khác, đảm bảo dữ liệu không bị mất và ứng dụng không bị gián đoạn.
