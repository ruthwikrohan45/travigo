package com.travigo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "proposals")
public class Proposal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "request_id")
    private TravelRequest request;

    @ManyToOne
    @JoinColumn(name = "agency_id")
    private Agency agency;

    @Column(columnDefinition = "TEXT")
    private String message;

    private Double price;
    private String pdfPath;
    private String status = "PENDING"; // PENDING, ACCEPTED

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public TravelRequest getRequest() { return request; }
    public void setRequest(TravelRequest request) { this.request = request; }
    public Agency getAgency() { return agency; }
    public void setAgency(Agency agency) { this.agency = agency; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public String getPdfPath() { return pdfPath; }
    public void setPdfPath(String pdfPath) { this.pdfPath = pdfPath; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
