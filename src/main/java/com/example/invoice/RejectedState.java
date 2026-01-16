
package com.example.invoice;

/// Only explicit implementation for edit;
/// all other actions are invalid
class RejectedState implements InvoiceState {
    private final String reason;
    RejectedState(String reason) { this.reason = reason; }
    public void edit(Invoice inv, String desc, double amt) {
        inv.setState(new DraftState());
        inv.edit(desc, amt);
    }
}
