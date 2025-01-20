package com.example.PNB.APIs.pnbServices;

import java.io.File;
import java.io.InputStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.itextpdf.forms.PdfAcroForm;
import com.itextpdf.forms.fields.PdfFormField;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfReader;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.example.PNB.APIs.PNBEntity.UserMasterEntity;
import com.example.PNB.APIs.PNBRepository.UserMasterRepository;

@Service
public class CertificateService {

    @Autowired
    private UserMasterRepository repository;

    @Value("${template.file.path}")
    private String templateFilePath;

    @Value("${output.file.directory}")
    private String outputDirectory;

    public String generatePdfCertificate(Long userId) {
        UserMasterEntity user = repository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Check if cert_link already exists
        if (user.getCertLink() != null && !user.getCertLink().isEmpty()) {
            throw new RuntimeException("PDF already exists for the username: " + user.getUserName());
        }

        String outputPdf = outputDirectory + "/Certificate_" + userId + ".pdf";

        File outputFile = new File(outputPdf);
        outputFile.getParentFile().mkdirs(); // Ensure the output directory exists

        try (InputStream templateStream = getClass().getClassLoader().getResourceAsStream(templateFilePath)) {
            if (templateStream == null) {
                throw new RuntimeException("PDF template '" + templateFilePath + "' not found in resources.");
            }

            try (PdfReader reader = new PdfReader(templateStream);
                 PdfWriter writer = new PdfWriter(outputPdf);
                 PdfDocument pdfDoc = new PdfDocument(reader, writer)) {

                PdfAcroForm form = PdfAcroForm.getAcroForm(pdfDoc, true);
                if (form != null) {
                    PdfFormField nameField = form.getField("text_1jixh");
                    if (nameField != null) {
                        nameField.setValue(user.getUserName());
                    } else {
                        throw new RuntimeException("Field 'text_1jixh' (user_name) not found in the PDF template.");
                    }

                    PdfFormField idField = form.getField("text_2dprj");
                    if (idField != null) {
                        idField.setValue(user.getRupenetCode());
                    } else {
                        throw new RuntimeException("Field 'text_2dprj' (rupenet_code) not found in the PDF template.");
                    }

                    PdfFormField stateField = form.getField("text_3ierp");
                    if (stateField != null) {
                        stateField.setValue(user.getState());
                    } else {
                        throw new RuntimeException("Field 'text_3ierp' (state) not found in the PDF template.");
                    }

                    form.flattenFields(); // Make the fields non-editable
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Error generating PDF", e);
        }

        // Save the certificate link to the database
        user.setCertLink(outputPdf);
        repository.save(user);

        return outputPdf;
    }
}