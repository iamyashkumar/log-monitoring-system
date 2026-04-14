package com.logmonitor.log_monitor.repository;

import com.logmonitor.log_monitor.model.LogEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LogEntryRepository extends JpaRepository<LogEntry, Long> {
    List<LogEntry> findByLevel(String level);
    List<LogEntry> findBySource(String source);
}