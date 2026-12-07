function f11172(arg0) {
  const obj = { id: arg0.id };
  const entries = Object.entries(arg0.options);
  HermesBuiltin.arraySpread(obj, fromEntries(entries.flatMap(function() { /* body not rendered: F9799 */ })));
  return obj;
}
