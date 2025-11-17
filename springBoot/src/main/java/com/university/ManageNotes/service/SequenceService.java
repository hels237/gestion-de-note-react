package com.university.ManageNotes.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SequenceService {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void resetUserSequence() {
        String sequenceName = findUserSequenceName();
        if (sequenceName != null) {
            try {
                entityManager.createNativeQuery(
                    "SELECT setval('" + sequenceName + "', COALESCE((SELECT MAX(id) FROM users), 0) + 1, false)"
                ).getSingleResult();
                System.out.println("✅ Users sequence '" + sequenceName + "' reset successfully");
            } catch (Exception e) {
                System.err.println("Failed to reset users sequence '" + sequenceName + "': " + e.getMessage());
            }
        } else {
            System.out.println("ℹ️ No users sequence found - using IDENTITY auto-increment");
        }
    }
    
    private String findUserSequenceName() {
        // Vérifie quelle séquence existe pour la table users
        String[] possibleSequences = {"users_id_seq", "users_seq"};
        
        for (String seqName : possibleSequences) {
            try {
                entityManager.createNativeQuery(
                    "SELECT 1 FROM information_schema.sequences WHERE sequence_name = '" + seqName + "'"
                ).getSingleResult();
                return seqName;
            } catch (Exception e) {
                // Séquence n'existe pas, continue
            }
        }
        return null;
    }

    @Transactional
    public void resetStudentSequence() {
        String sequenceName = findStudentSequenceName();
        if (sequenceName != null) {
            try {
                entityManager.createNativeQuery(
                    "SELECT setval('" + sequenceName + "', COALESCE((SELECT MAX(id) FROM students), 0) + 1, false)"
                ).getSingleResult();
                System.out.println("✅ Students sequence '" + sequenceName + "' reset successfully");
            } catch (Exception e) {
                System.err.println("Failed to reset students sequence '" + sequenceName + "': " + e.getMessage());
            }
        } else {
            System.out.println("ℹ️ No students sequence found - using IDENTITY auto-increment");
        }
    }
    
    private String findStudentSequenceName() {
        // Vérifie quelle séquence existe pour la table students
        String[] possibleSequences = {"students_id_seq", "students_seq"};
        
        for (String seqName : possibleSequences) {
            try {
                entityManager.createNativeQuery(
                    "SELECT 1 FROM information_schema.sequences WHERE sequence_name = '" + seqName + "'"
                ).getSingleResult();
                return seqName;
            } catch (Exception e) {
                // Séquence n'existe pas, continue
            }
        }
        return null;
    }
}