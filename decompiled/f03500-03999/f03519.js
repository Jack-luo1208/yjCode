function disableQueue() {
  closure_1_3.default(closure_1_5, "Native animated module is not available");
  clearImmediate(closure_1_13);
  closure_1_13 = setImmediate(closure_1_20.flushQueue);
}
