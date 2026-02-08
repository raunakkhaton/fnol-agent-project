
package com.example.fnol.model;

public class ExtractedFields {

    private String policyNumber;
    private String policyHolderName;

    private String incidentDate;
    private String incidentTime;
    private String location;
    private String description;

    private String claimant;
    private String thirdParties;
    private String contactDetails;

    private String assetType;
    private String assetId;
    private Double estimatedDamage;

    private String claimType;
    private String attachments;
    private Double initialEstimate;

    public String getPolicyNumber() { return policyNumber; }
    public void setPolicyNumber(String policyNumber) { this.policyNumber = policyNumber; }

    public String getPolicyHolderName() { return policyHolderName; }
    public void setPolicyHolderName(String policyHolderName) { this.policyHolderName = policyHolderName; }

    public String getIncidentDate() { return incidentDate; }
    public void setIncidentDate(String incidentDate) { this.incidentDate = incidentDate; }

    public String getIncidentTime() { return incidentTime; }
    public void setIncidentTime(String incidentTime) { this.incidentTime = incidentTime; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getClaimant() { return claimant; }
    public void setClaimant(String claimant) { this.claimant = claimant; }

    public String getThirdParties() { return thirdParties; }
    public void setThirdParties(String thirdParties) { this.thirdParties = thirdParties; }

    public String getContactDetails() { return contactDetails; }
    public void setContactDetails(String contactDetails) { this.contactDetails = contactDetails; }

    public String getAssetType() { return assetType; }
    public void setAssetType(String assetType) { this.assetType = assetType; }

    public String getAssetId() { return assetId; }
    public void setAssetId(String assetId) { this.assetId = assetId; }

    public Double getEstimatedDamage() { return estimatedDamage; }
    public void setEstimatedDamage(Double estimatedDamage) { this.estimatedDamage = estimatedDamage; }

    public String getClaimType() { return claimType; }
    public void setClaimType(String claimType) { this.claimType = claimType; }

    public String getAttachments() { return attachments; }
    public void setAttachments(String attachments) { this.attachments = attachments; }

    public Double getInitialEstimate() { return initialEstimate; }
    public void setInitialEstimate(Double initialEstimate) { this.initialEstimate = initialEstimate; }
}
