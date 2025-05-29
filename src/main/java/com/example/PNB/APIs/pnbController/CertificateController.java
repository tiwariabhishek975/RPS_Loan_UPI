package com.example.PNB.APIs.pnbController;

import com.example.PNB.APIs.pnbServices.CertificateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class CertificateController {

    @Autowired
    private CertificateService certificateService;

    @PostMapping("/generate-certificate")
    public ResponseEntity<Map<String, String>> generateCertificate(
            @RequestHeader("AuthorizationKey") String authKey,
            @RequestHeader("sessionid") String sessionId,
            @RequestBody Map<String, String> request) {

        Long userId = Long.parseLong(request.get("UserId"));
        try {
            String certLink = certificateService.generatePdfCertificate(userId);
            Map<String, String> response = new java.util.HashMap<>();
            response.put("message", "Certificate generated successfully");
            response.put("downloadLink", "/api/download-certificate/" + userId);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace(); // Print full stack trace
            Map<String, String> errorResponse = new java.util.HashMap<>();
            errorResponse.put("message", "Error generating PDF");
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED)
                    .body(errorResponse);
        }
    }

    @GetMapping("/download-certificate/{userId}")
    public ResponseEntity<?> downloadCertificate(@PathVariable Long userId) {
        try {
            return certificateService.getCertificateFileResponse(userId);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
}
