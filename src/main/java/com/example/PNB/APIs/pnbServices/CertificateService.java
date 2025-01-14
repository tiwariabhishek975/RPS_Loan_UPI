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

    // Inject configurable file paths from application.properties
    @Value("${template.file.path}")
    private String templateFilePath;

    @Value("${output.file.directory}")
    private String outputDirectory;

    public String generatePdfCertificate(Long userId) {
        UserMasterEntity user = repository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Check if cert_link is empty for the user
        if (user.getCertLink() != null && !user.getCertLink().isEmpty()) {
            return user.getCertLink(); // Return existing certificate link
        }

        // File paths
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

                // Access the form fields in the template
                PdfAcroForm form = PdfAcroForm.getAcroForm(pdfDoc, true);
                if (form != null) {
                    // Map the fields in the PDF template to the expected fields in the code
                    PdfFormField nameField = form.getField("text_1jixh"); // PDF field for rupenet_bc_name
                    if (nameField != null) {
                        nameField.setValue(user.getUserName());
                    } else {
                        throw new RuntimeException("Field 'text_1jixh' (rupenet_bc_name) not found in the PDF template.");
                    }

                    PdfFormField idField = form.getField("text_2dprj"); // PDF field for rupenet_bc_id
                    if (idField != null) {
                        idField.setValue(user.getRupenetBcId());
                    } else {
                        throw new RuntimeException("Field 'text_2dprj' (rupenet_bc_id) not found in the PDF template.");
                    }

                    PdfFormField stateField = form.getField("text_3ierp"); // PDF field for rupenet_bc_state
                    if (stateField != null) {
                        stateField.setValue(user.getRupenetBcState());
                    } else {
                        throw new RuntimeException("Field 'text_3ierp' (rupenet_bc_state) not found in the PDF template.");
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