function getEntries() {
  const _default = closure_1_6.default;
  const entries = _default.getEntries();
  return entries.map(closure_1_3.rawToPerformanceEntry);
}
