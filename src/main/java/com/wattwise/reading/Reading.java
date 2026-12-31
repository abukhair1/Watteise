package com.wattwise.reading;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="electricity_readings", uniqueConstraints=@UniqueConstraint(
    name="uk_home_month", columnNames={"home_name","reading_month"}))
public class Reading {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="home_name", nullable=false, length=100) private String homeName;
    @Column(name="reading_month", nullable=false, length=7) private String readingMonth;
    @Column(nullable=false) private Integer units;
    @Column(name="rate_per_unit", nullable=false, precision=10, scale=2) private BigDecimal ratePerUnit;
    @Column(name="created_at", nullable=false) private LocalDateTime createdAt;

    protected Reading() {}
    public Reading(String homeName, String readingMonth, Integer units, BigDecimal ratePerUnit) {
        this.homeName=homeName; this.readingMonth=readingMonth; this.units=units;
        this.ratePerUnit=ratePerUnit; this.createdAt=LocalDateTime.now();
    }
    public Long getId(){return id;} public String getHomeName(){return homeName;}
    public String getReadingMonth(){return readingMonth;} public Integer getUnits(){return units;}
    public BigDecimal getRatePerUnit(){return ratePerUnit;} public LocalDateTime getCreatedAt(){return createdAt;}
    public BigDecimal getEstimatedBill(){return ratePerUnit.multiply(BigDecimal.valueOf(units));}
}
