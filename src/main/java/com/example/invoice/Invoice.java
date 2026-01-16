
package com.example.invoice;

public class Invoice {
    private InvoiceState state = new DraftState();
    private double amount;
    private String description;

    void setState(InvoiceState state) { this.state = state; }

    // delegates to state
    public void edit(String desc, double amt) { state.edit(this, desc, amt); }
    public void submit() { state.submit(this); }
    public void approve() { state.approve(this); }
    public void reject(String reason) { state.reject(this, reason); }
    public void pay() { state.pay(this); }

    public String status() { return state.name(); }

    // package-private setters for states
    void setDescription(String desc) { this.description = desc; }
    void setAmount(double amt) { this.amount = amt; }
}
