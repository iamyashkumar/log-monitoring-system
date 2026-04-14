package com.logmonitor.log_monitor.service;

import com.logmonitor.log_monitor.model.LogEntry;
import com.logmonitor.log_monitor.repository.LogEntryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LogEntryService {

    private final LogEntryRepository repository;

    public LogEntry save(LogEntry logEntry) {
        return repository.save(logEntry);
    }

    public List<LogEntry> getAll() {
        return repository.findAll();
    }

    public List<LogEntry> getByLevel(String level) {
        return repository.findByLevel(level);
    }

    public List<LogEntry> getBySource(String source) {
        return repository.findBySource(source);
    }
}