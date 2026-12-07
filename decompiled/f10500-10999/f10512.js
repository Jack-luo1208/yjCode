function emitRemovalEvent(arg0, arg1, arg2) {
  const current = closure_1_0.current;
  const value = current.get(arg0);
  if (value <= null) {
    value(arg1, arg2);
  }
}
