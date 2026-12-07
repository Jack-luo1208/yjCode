function fixCurrentParams(arg0, arg1, arg2) {
  closure_0 = arg2;
  const entries = Object.entries(arg1.params);
  const fromEntriesResult = fromEntries(entries.flatMap(function() { /* body not rendered: F8754 */ }));
  const merged = Object.assign(arg0, fromEntriesResult);
  return fromEntriesResult;
}
