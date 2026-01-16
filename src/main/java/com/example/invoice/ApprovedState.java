
package com.example.invoice;

/// Only explicit implementation for pay and edit;
/// all other actions are invalid
class ApprovedState implements InvoiceState {
    public void pay(Invoice inv) { inv.setState(new PaidState()); }
    public void edit(Invoice inv, String desc, double amt) {
        inv.setState(new DraftState());
        inv.edit(desc, amt);
    }
}
