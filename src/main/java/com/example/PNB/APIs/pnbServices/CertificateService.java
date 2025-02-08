package com.example.PNB.APIs.pnbServices;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.itextpdf.forms.PdfAcroForm;
import com.itextpdf.forms.fields.PdfFormField;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfReader;
import com.itextpdf.kernel.pdf.PdfWriter;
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

        StateMasterEntity stateMaster = stateRepository.findByStateId(Integer.parseInt(user.getState()))
                .orElseThrow(() -> new RuntimeException("State not found"));
        String stateName = stateMaster.getStateName();

        // Ensure output directory ends with a slash
        if (!outputDirectory.endsWith(File.separator)) {
            outputDirectory += File.separator;
        }

        String outputPdf = outputDirectory + "Certificate_" + userId + ".pdf";
        File outputDir = new File(outputDirectory);

        // Ensure the directory exists
        if (!outputDir.exists() && !outputDir.mkdirs()) {
            throw new RuntimeException("Failed to create output directory: " + outputDirectory);
        }

        try (InputStream templateStream = getClass().getClassLoader().getResourceAsStream(templateFilePath)) {
            if (templateStream == null) {
                throw new RuntimeException("PDF template '" + templateFilePath + "' not found in resources.");
            }

            try (PdfReader reader = new PdfReader(templateStream);
                 PdfWriter writer = new PdfWriter(outputPdf);
                 PdfDocument pdfDoc = new PdfDocument(reader, writer)) {

                PdfAcroForm form = PdfAcroForm.getAcroForm(pdfDoc, true);
                if (form != null) {
                    fillPdfField(form, "text_1jixh", user.getUserName());
                    fillPdfField(form, "text_2dprj", user.getRupenetCode());
                    fillPdfField(form, "text_3ierp", stateName);
                    form.flattenFields();
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Error generating PDF: " + e.getMessage(), e);
        }

        user.setCertLink(outputPdf);
        user.setCertDate(LocalDate.now());
        user.setDownloadedToday(false);
        userRepository.save(user);

        return outputPdf;
    }

    private void fillPdfField(PdfAcroForm form, String fieldName, String value) {
        PdfFormField field = form.getField(fieldName);
        if (field != null && value != null) {
            field.setValue(value);
        }
    }

    public ResponseEntity<?> getCertificateFileResponse(Long userId) {
        LocalDate today = LocalDate.now();
        UserMasterEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getCertDate() == null || user.getCertDate().isBefore(today)) {
            user.setCertDate(today);
            user.setDownloadedToday(false);
        }

        if (user.isDownloadedToday()) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Certificate already downloaded for today.");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }

        Path path = Paths.get(user.getCertLink());
        if (!Files.exists(path)) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Certificate file not found: " + path.toString());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
        }

        byte[] fileContent;
        try {
            fileContent = Files.readAllBytes(path);
        } catch (IOException e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Error reading the certificate file: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }

        user.setDownloadedToday(true);
        userRepository.save(user);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "Certificate_" + userId + ".pdf");

        return ResponseEntity.ok().headers(headers).body(fileContent);
    }
}
