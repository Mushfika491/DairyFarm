package com.example.dairyfarm.Sinthia.Accountant.model;

public class ResourceRequest {
    private String requestId;
    private String resourceType;
    private String itemDetails;
    private String status;

    public ResourceRequest(String requestId, String resourceType, String itemDetails, String status) {
        this.requestId = requestId;
        this.resourceType = resourceType;
        this.itemDetails = itemDetails;
        this.status = status;
    }

    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }
    public String getResourceType() { return resourceType; }
    public void setResourceType(String resourceType) { this.resourceType = resourceType; }
    public String getItemDetails() { return itemDetails; }
    public void setItemDetails(String itemDetails) { this.itemDetails = itemDetails; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}