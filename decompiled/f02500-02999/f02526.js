function takeRecords() {
  const items = [];
  let mapped = items;
  if (this[closure_1_9] <= null) {
    const _default = closure_1_2.default;
    const takeRecordsResult = _default.takeRecords(tmp[tmp2], true);
    mapped = items;
    if (takeRecordsResult) {
      mapped = items;
      if (takeRecordsResult.length > 0) {
        mapped = takeRecordsResult.map(closure_1_1.rawToPerformanceEntry);
      }
    }
  }
  return mapped;
}
