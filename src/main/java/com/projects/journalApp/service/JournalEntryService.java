package com.projects.journalApp.service;

import com.projects.journalApp.entity.JournalEntry;
import com.projects.journalApp.entity.User;
import com.projects.journalApp.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Component
public class JournalEntryService {

    @Autowired
    JournalEntryRepository journalEntryRepository;

    @Autowired
    UserService userService;

    private static final Logger logger = LoggerFactory.getLogger(JournalEntryService.class);

    @Transactional
    public void saveEntry(JournalEntry journalEntry, String username){
        try {
            User user = userService.findByUserName(username);
            JournalEntry savedEntry = journalEntryRepository.save((journalEntry));
            user.getJournalEntries().add(savedEntry);
            userService.saveUser(user);
        } catch (Exception e) {
            logger.error("Error found in saveEntry", e);
            throw new RuntimeException("An error occurred while saving entry, ",e);
        }
    }

    public Optional<JournalEntry> getJournalById(ObjectId journalId){
        return journalEntryRepository.findById(journalId);
    }

    public boolean deleteById(ObjectId journalId, String username){
        User user = userService.findByUserName(username);
        boolean removed = user.getJournalEntries().removeIf(journal -> journal.getId().equals(journalId));
        if(removed){
            journalEntryRepository.deleteById(journalId);
            userService.saveUser(user);
            return true;
        } return false;
    }

    public JournalEntry updateJournalById(ObjectId journalId, JournalEntry newEntry){
        JournalEntry entry = journalEntryRepository.findById(journalId).orElse(null);
        if(entry != null){
            entry.setTitle(newEntry.getTitle() != null && !newEntry.getTitle().isEmpty() ? newEntry.getTitle() : entry.getTitle());
            entry.setContent(newEntry.getContent() != null && !newEntry.getContent().isEmpty() ? newEntry.getContent() : entry.getContent());
            journalEntryRepository.save(entry);

            return entry;
        }
        return null;
    }
}
