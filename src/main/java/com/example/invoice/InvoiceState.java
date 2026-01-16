
package com.example.invoice;

/// By default, if an action is not handled in a specific State, it will throw an exception
public interface InvoiceState {
    default void edit(Invoice inv, String desc, double amt) { illegal("edit"); }
    default void submit(Invoice inv) { illegal("submit"); }
    default void approve(Invoice inv) { illegal("approve"); }
    default void reject(Invoice inv, String reason) { illegal("reject"); }
    default void pay(Invoice inv) { illegal("pay"); }

    // created separate methods to avoid code duplicates
    default String name() { return getClass().getSimpleName(); }
    private void illegal(String op) {
        throw new IllegalStateException(op + " not allowed in state " + name());
    }
}
