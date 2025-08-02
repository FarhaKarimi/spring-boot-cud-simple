package com.frhd.springboot.service.Impl;

import com.frhd.springboot.model.SoftwareEngineer;
import com.frhd.springboot.repository.SoftwareEngineerRepository;
import com.frhd.springboot.service.SoftwareEngineerService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SoftwareEngineerServiceImpl implements SoftwareEngineerService {

    private final SoftwareEngineerRepository repository;

    public SoftwareEngineerServiceImpl(SoftwareEngineerRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<SoftwareEngineer> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<SoftwareEngineer> findById(Integer id) {
        return repository.findById(id);
    }

    @Override
    public SoftwareEngineer save(SoftwareEngineer engineer) {
        return repository.save(engineer);
    }

    @Override
    public void deleteById(Integer id) {
        repository.deleteById(id);
    }
}
