package com.example.farmarcie.service;

import com.example.farmarcie.repository.StatisticiRepository;
import jakarta.websocket.OnClose;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class StatisticiService {
    private final StatisticiRepository statisticiRepository;

    public StatisticiService(StatisticiRepository statisticiRepository) {
        this.statisticiRepository = statisticiRepository;
    }
    public Float getMoneyMadeToday() {
        return statisticiRepository.getMoneyMadeToday();
    }

    public Float getMoneyMadeThisMonth() {
        return statisticiRepository.getMoneyMadeThisMonth();
    }

    public Float getMoneyMadeThisYear() {
        return statisticiRepository.getMoneyMadeThisYear();
    }

    public Float getMoneySpentToday() {
        return statisticiRepository.getMoneySpentToday();
    }

    public Float getMoneySpentThisMonth() {
        return statisticiRepository.getMoneySpentThisMonth();
    }

    public Float getMoneySpentThisYear() {
        return statisticiRepository.getMoneySpentThisYear();
    }

    public List<Map<String, Float>> getBestPerformingProducers() {
        return statisticiRepository.getBestPerformingProducers();
    }

    public List<Map<String, Object>> getMedicamentStatisticsForCurrentYear() {
        return statisticiRepository.getMedicamentStatisticsForCurrentYear();
    }

    public List<Map<String, Object>> getClientSpendingDetails() {
        return statisticiRepository.getClientSpendingDetails();
    }

    public List<Map<String, Object>> getAngajatiCommandDetails() {
        return statisticiRepository.getAngajatiCommandDetails();
    }

    public List<Map<String, Object>> getAngajatiVanzariDetails() {
        return statisticiRepository.getAngajatiVanzariDetails();
    }

}
