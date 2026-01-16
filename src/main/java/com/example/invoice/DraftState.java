
package com.example.invoice;

/// Only explicit implementation for submit and edit;
/// all other actions are invalid
class DraftState implements InvoiceState {
    public void edit(Invoice inv, String desc, double amt) {
        inv.setDescription(desc);
        inv.setAmount(amt);
    }
    public void submit(Invoice inv) { inv.setState(new SubmittedState()); }
}
