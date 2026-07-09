package Teste.Final.demo.CooperativeMagmentSystem.Exception;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ApiError {
    private LocalDateTime timestamp;
    private  int Status;

    private String error;

    private String message;
}
