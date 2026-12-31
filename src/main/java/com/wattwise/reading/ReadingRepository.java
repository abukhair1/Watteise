package com.wattwise.reading;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface ReadingRepository extends JpaRepository<Reading,Long> {
    List<Reading> findByHomeNameIgnoreCaseOrderByReadingMonthAsc(String homeName);
    Optional<Reading> findByHomeNameIgnoreCaseAndReadingMonth(String homeName, String readingMonth);
}
