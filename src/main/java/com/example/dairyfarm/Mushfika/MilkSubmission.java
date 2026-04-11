package com.example.dairyfarm.Mushfika;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Random;

public class MilkSubmission extends Milk implements Serializable {
    private String submissionId, status;

    private LocalDate supplyDate;


    public MilkSubmission(String milkType, double quantity, LocalDate supplyDate) {
        super(milkType, quantity);
        this.setSubmissionId(this.generateSubmissionId());
        this.status = "Pending";
        this.supplyDate = supplyDate;
    }

    public MilkSubmission(String submissionId,String milkId,String milkType, double quantity,String status, LocalDate supplyDate) {
        super(milkType, quantity);
        this.setMilkId(milkId);
        this.submissionId = submissionId;
        this.status = status;
        this.supplyDate = supplyDate;
    }



    public String getSubmissionId() {
        return submissionId;
    }

    public void setSubmissionId(String submissionId) {
        this.submissionId = submissionId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    public LocalDate getSupplyDate() {
        return supplyDate;
    }

    public void setSupplyDate(LocalDate supplyDate) {
        this.supplyDate = supplyDate;
    }

    public String generateSubmissionId(){
        Random random = new Random();
        String id = Integer.toString(random.nextInt(10,99));
        return "S-" + id;
    }

    @Override
    public String toString() {
        return "MilkSubmission :" +"\n" +
                "SubmissionId = " + submissionId + "\n" + super.toString() + "\n" +
                "SupplyDate = " + supplyDate + "\n"+"Status = " + status + "\n\n"
                ;
    }
}
