function get() {
  return { length: 0, item() { /* body not rendered: F10492 */ }, contains() { /* body not rendered: F10493 */ } };
}
