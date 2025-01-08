package com.example.PNB.APIs.pnbController;
import com.example.PNB.APIs.pnbServices.CertificateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
//
import java.util.Map;

@RestController
@RequestMapping("/api")
public class CertificateController {

    @Autowired
    private CertificateService CertificateService;

    @PostMapping("/generate-certificate")
    public ResponseEntity<String> generateCertificate(
            @RequestHeader("AuthorizationKey") String authKey,
            @RequestHeader("sessionid") String sessionId,
            @RequestBody Map<String, String> request) {

        Long userId = Long.parseLong(request.get("UserId"));
        String certLink = CertificateService.generatePdfCertificate(userId);

        return ResponseEntity.ok(certLink);
    }
}
