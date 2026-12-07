function getEntriesByName(arg0, arg1) {
  if (arg1 <= null) {
    if (!closure_1_8.includes(arg1)) {
      const _console = console;
      console.warn("Deprecated API for given entry type.");
      return [];
    }
  }
  let result;
  const getEntriesByName = closure_1_6.default.getEntriesByName;
  const _default = closure_1_6.default;
  if (arg1 != null) {
    result = closure_1_3.performanceEntryTypeToRaw(arg1);
  }
  const entriesByName = getEntriesByName(arg0, result);
  return entriesByName.map(closure_1_3.rawToPerformanceEntry);
}
