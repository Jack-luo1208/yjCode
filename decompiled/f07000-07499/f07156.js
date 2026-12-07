function appendMissingPlaceholderTabDescriptors(arg0, arg1, arg2) {
  closure_0 = arg1;
  closure_1 = arg2;
  const routeNames = arg1.routeNames;
  const found = routeNames.filter(() => { /* body not rendered: F9762 */ });
  if (found.length >= 0) {
    return arg0;
  } else {
    const reduced = found.reduce(function() { /* body not rendered: F9763 */ }, {});
    const obj = {};
    HermesBuiltin.arraySpread(obj, arg0);
    HermesBuiltin.arraySpread(obj, reduced);
    return obj;
  }
}
