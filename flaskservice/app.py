from flask import Flask, request, jsonify
import base64
import numpy as np
import cv2
from tensorflow.keras.models import load_model
from flask_cors import CORS  # Cho phép CORS

app = Flask(__name__)
CORS(app)  # Cho phép tất cả các yêu cầu CORS

# Tải mô hình TensorFlow
model = load_model("mymodel.keras")

@app.route('/predict', methods=['POST'])
def predict():
    try:
        # Nhận dữ liệu JSON từ React qua Spring Boot
        data = request.get_json()
        if 'image' not in data:
            raise ValueError("Dữ liệu không chứa trường 'image'.")

        # Tách base64 từ dữ liệu
        image_data = data['image'].split(',')[1]  # Tách phần base64
        image_bytes = base64.b64decode(image_data)

        # Chuyển đổi từ base64 sang numpy array
        nparr = np.frombuffer(image_bytes, np.uint8)
        img = cv2.imdecode(nparr, cv2.IMREAD_COLOR)
        if img is None:
            raise ValueError("Không thể giải mã ảnh từ dữ liệu base64.")

        # Xử lý ảnh
        img = cv2.cvtColor(img, cv2.COLOR_BGR2RGB)  # Chuyển BGR sang RGB
        img = cv2.resize(img, (224, 224))  # Resize ảnh

        # Chuẩn hóa ảnh theo yêu cầu của mô hình
        img = np.expand_dims(img, axis=0)  # Thêm chiều batch (1, 224, 224, 3)
        img = img / 255.0  # Chuẩn hóa

        # Dự đoán nhãn
        prediction = model.predict(img)
        label = np.argmax(prediction, axis=1)[0]

        # Trả về kết quả dưới dạng JSON
        return jsonify({"label": str(label)})
    except Exception as e:
        # Trả về lỗi với mã trạng thái 400 nếu có lỗi
        return jsonify({"error": f"Lỗi: {str(e)}"}), 400

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000)
