package com.Leadservices.API.services;

import com.Leadservices.API.dto.PartnerDto;
import com.Leadservices.API.entity.Partner;
import com.Leadservices.API.exceptions.ValidationException;
import com.Leadservices.API.repository.PartnerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PartnerService {
    private final PartnerRepository partnerRepository;

    @Transactional
    public Partner createPartner(PartnerDto dto) {
        // Validate unique contact number
        if (partnerRepository.findByContactPhone(dto.getContactNumber()).isPresent()) {
            throw new ValidationException("Partner with contact number " + dto.getContactNumber() + " already exists");
        }

        // Validate unique email
        if (partnerRepository.findByContactEmail(dto.getEmail()).isPresent()) {
            throw new ValidationException("Partner with email " + dto.getEmail() + " already exists");
        }

        Partner partner = new Partner();
        partner.setName(dto.getName());
        partner.setContactPhone(dto.getContactNumber());
        partner.setContactEmail(dto.getEmail());
        partner.setBusinessType(dto.getBusinessType());
        partner.setAddress(dto.getAddress());
        return partnerRepository.save(partner);
    }

    public List<Partner> getAllPartners() {
        return partnerRepository.findAll();
    }

    public List<Long> getAllPartnerIds() {
        return partnerRepository.findAll()
                .stream()
                .map(Partner::getId)
                .collect(Collectors.toList());
    }
}