package com.wattwise.reading;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins="*")
public class ReadingController {
    private final ReadingRepository repository;
    public ReadingController(ReadingRepository repository){this.repository=repository;}

    @GetMapping("/health")
    public Map<String,Object> health(){return Map.of("status","UP","service","WattWise API");}

    @GetMapping("/readings")
    public List<Map<String,Object>> readings(@RequestParam(defaultValue="Home") String homeName){
        return repository.findByHomeNameIgnoreCaseOrderByReadingMonthAsc(homeName)
            .stream().map(this::toMap).collect(Collectors.toList());
    }

    @PostMapping("/readings")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String,Object> create(@Valid @RequestBody CreateReadingRequest request){
        if(repository.findByHomeNameIgnoreCaseAndReadingMonth(request.homeName(),request.readingMonth()).isPresent())
            throw new DuplicateReadingException("A reading already exists for this home and month.");
        Reading saved=repository.save(new Reading(request.homeName().trim(),request.readingMonth(),request.units(),request.ratePerUnit()));
        return toMap(saved);
    }

    @GetMapping("/readings/summary")
    public Map<String,Object> summary(@RequestParam(defaultValue="Home") String homeName){
        List<Reading> rows=repository.findByHomeNameIgnoreCaseOrderByReadingMonthAsc(homeName);
        if(rows.isEmpty()) return Map.of("homeName",homeName,"totalReadings",0,"totalUnits",0,"totalBill",BigDecimal.ZERO,"averageUnits",0);
        int totalUnits=rows.stream().mapToInt(Reading::getUnits).sum();
        BigDecimal totalBill=rows.stream().map(Reading::getEstimatedBill).reduce(BigDecimal.ZERO,BigDecimal::add);
        double avg=rows.stream().mapToInt(Reading::getUnits).average().orElse(0);
        Reading latest=rows.get(rows.size()-1);
        return Map.of("homeName",homeName,"totalReadings",rows.size(),"totalUnits",totalUnits,
            "totalBill",totalBill,"averageUnits",Math.round(avg*100.0)/100.0,
            "latestMonth",latest.getReadingMonth(),"latestUnits",latest.getUnits(),
            "latestEstimatedBill",latest.getEstimatedBill());
    }

    private Map<String,Object> toMap(Reading r){
        return Map.of("id",r.getId(),"homeName",r.getHomeName(),"readingMonth",r.getReadingMonth(),
            "units",r.getUnits(),"ratePerUnit",r.getRatePerUnit(),"estimatedBill",r.getEstimatedBill(),
            "createdAt",r.getCreatedAt());
    }
}
