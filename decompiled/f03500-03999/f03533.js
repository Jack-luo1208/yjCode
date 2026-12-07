function setWaitingForIdentifier(arg0) {
  const tmp = closure_1_18;
  if (!tmp) {
    closure_1_9.add(arg0);
    closure_1_10 = true;
    const tmp5 = closure_1_13;
    if (tmp5) {
      const _clearImmediate = clearImmediate;
      clearImmediate(closure_1_13);
    }
  }
}
