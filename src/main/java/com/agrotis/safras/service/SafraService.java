package com.agrotis.safras.service;

import com.agrotis.safras.domain.Safra;
import com.agrotis.safras.repository.SafraRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class SafraService {

    private final SafraRepository safraRepository;
    private final NotificationService notificationService;

    @Autowired
    public SafraService(SafraRepository safraRepository, NotificationService notificationService) {
        this.safraRepository = safraRepository;
        this.notificationService = notificationService;
    }

    public Safra findById(Long id) {
        return safraRepository.findById(id).get();
    }

    public List<Safra> findAll() {
        return safraRepository.findAll();
    }

    @Transactional(rollbackFor = RuntimeException.class)
    public Safra create(Safra safra) throws Exception {
        Safra saved = safraRepository.save(safra);
        notificationService.notificarCadastro(saved);
        return saved;
    }

    public Safra update(Long id, Safra safraRequest) {
        Safra existing = findById(id);
        existing.setName(safraRequest.getName());
        existing.setCropType(safraRequest.getCropType());
        existing.setArea(safraRequest.getArea());
        existing.setExpectedYield(safraRequest.getExpectedYield());
        existing.setStartDate(safraRequest.getStartDate());
        existing.setEndDate(safraRequest.getEndDate());
        return existing;
    }

    @Transactional
    public void delete(Long id) {
        Safra safra = findById(id);
        safraRepository.delete(safra);
    }
}
