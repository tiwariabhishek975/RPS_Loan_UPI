package com.example.PNB.APIs.pnbServices;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.UserMasterEntity;
import com.example.PNB.APIs.PNBEntity.StateMasterEntity;
import com.example.PNB.APIs.PNBRepository.UserMasterRepository;
import com.example.PNB.APIs.PNBRepository.StateMasterRepository;

@Service
public class CertificateService {

    @Autowired
    private UserMasterRepository userRepository;

    @Autowired
    private StateMasterRepository stateRepository;

    @Value("${template.file.path}")
    private String templateFilePath;

    @Value("${output.file.directory}")
    private String outputDirectory;

    public String generatePdfCertificate(Long userId) {
        UserMasterEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getCertLink() != null && !user.getCertLink().isEmpty()) {
            throw new RuntimeException("PDF already exists for the username: " + user.getUserName());
        }

        // Fetch the state name from new_state table based on the state field in user_master table
        String state = user.getState();
        StateMasterEntity stateMaster = stateRepository.findByStateId(Integer.parseInt(state))
                .orElseThrow(() -> new RuntimeException("State not found"));

        String stateName = stateMaster.getStateName();
        // Simulating PDF creation logic...

        String outputPdf = outputDirectory + "/Certificate_" + userId + ".pdf";
        user.setCertLink(outputPdf);
        user.setCertDate(LocalDate.now());
        user.setDownloadedToday(false); // Reset downloadedToday when a new certificate is generated
        userRepository.save(user);

        return outputPdf;
    }

    public ResponseEntity<byte[]> getCertificateFileResponse(Long userId) {
        LocalDate today = LocalDate.now();

        UserMasterEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // New condition: If cert_date is in the past and user hasn't downloaded today
        if (user.getCertDate() != null && user.getCertDate().isBefore(today)) {
            user.setCertDate(today);
            user.setDownloadedToday(true);
            userRepository.save(user);
        } else if (user.isDownloadedToday()) {
            throw new RuntimeException("Certificate already downloaded for today.");
        }

        // Simulate fetching the certificate file
        Path path = Paths.get(user.getCertLink());
        byte[] fileContent;

        try {
            fileContent = Files.readAllBytes(path);
        } catch (IOException e) {
            throw new RuntimeException("Error reading the certificate file: " + e.getMessage());
        }

        // Update the downloaded_today flag
        user.setDownloadedToday(true);
        userRepository.save(user);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "Certificate_" + userId + ".pdf");

        return ResponseEntity.ok().headers(headers).body(fileContent);
    }
}
