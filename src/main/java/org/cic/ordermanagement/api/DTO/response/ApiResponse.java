package org.cic.ordermanagement.api.DTO.response;

public class ApiResponse<T>
{
        private String status;
        private String message;
        private T data;

        // Constructors
        public ApiResponse() {}

        public ApiResponse(String status, String message, T data) {
            this.status = status;
            this.message = message;
            this.data = data;
        }

        // Static factories (IMPORTANT)
        public static <T> ApiResponse<T> success(String message, T data) {
            return new ApiResponse<>("SUCCESS", message, data);
        }

        public static <T> ApiResponse<T> error(String message, T data) {
            return new ApiResponse<>("FAILED", message, data);
        }

        public String getStatus() { return status; }
        public String getMessage() { return message; }
        public T getData() { return data; }

        public void setStatus(String status) { this.status = status; }
        public void setMessage(String message) { this.message = message; }
        public void setData(T data) { this.data = data; }

}
