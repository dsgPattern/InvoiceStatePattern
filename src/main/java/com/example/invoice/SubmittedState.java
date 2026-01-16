
package com.example.invoice;

/// Only explicit implementation for edit, approve and reject;
/// all other actions are invalid
class SubmittedState implements InvoiceState {
    public void approve(Invoice inv) { inv.setState(new ApprovedState()); }
    public void reject(Invoice inv, String reason) { inv.setState(new RejectedState(reason)); }
    public void edit(Invoice inv, String desc, double amt) {
        inv.setState(new DraftState());
        inv.edit(desc, amt); // reuse Draft behavior
    }
}
