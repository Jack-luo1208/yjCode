function getEntriesByType(arg0) {
  if (arg0 <= null) {
    if (!closure_1_8.includes(arg0)) {
      const _console = console;
      console.warn("Deprecated API for given entry type.");
      return [];
    }
  }
  const _default = closure_1_6.default;
  const entriesByType = _default.getEntriesByType(closure_1_3.performanceEntryTypeToRaw(arg0));
  return entriesByType.map(closure_1_3.rawToPerformanceEntry);
}
