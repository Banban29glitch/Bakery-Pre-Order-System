package bakery.model;

/** Life cycle of an order: PLACED -> CONFIRMED -> READY -> COLLECTED (or CANCELLED). */
public enum OrderStatus { PLACED, CONFIRMED, READY, COLLECTED, CANCELLED }
