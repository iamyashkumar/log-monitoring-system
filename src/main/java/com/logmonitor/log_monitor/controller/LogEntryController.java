package com.logmonitor.log_monitor.controller;

import com.logmonitor.log_monitor.model.LogEntry;
import com.logmonitor.log_monitor.service.LogEntryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/logs")
@RequiredArgsConstructor
public class LogEntryController {

    private final LogEntryService service;

    @PostMapping
    public LogEntry create(@RequestBody LogEntry logEntry) {
        return service.save(logEntry);
    }

    @GetMapping
    public List<LogEntry> getAll() {
        return service.getAll();
    }

    @GetMapping("/level/{level}")
    public List<LogEntry> getByLevel(@PathVariable String level) {
        return service.getByLevel(level);
    }

    @GetMapping("/source/{source}")
    public List<LogEntry> getBySource(@PathVariable String source) {
        return service.getBySource(source);
    }
}