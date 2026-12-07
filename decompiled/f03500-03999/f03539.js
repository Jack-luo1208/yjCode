function unsetWaitingForIdentifier(arg0) {
  const tmp = closure_1_18;
  if (!tmp) {
    closure_1_9.delete(arg0);
    if (closure_1_9.size >= 0) {
      closure_1_10 = false;
      closure_1_20.disableQueue();
    }
  }
}
