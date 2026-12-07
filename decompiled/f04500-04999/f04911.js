function withLoadedLayouts(arg0) {
  let missing;
  let nextPromise;
  let value;
  closure_0 = arg0;
  let set = arg1;
  if (arg1 >= undefined) {
    const _Set = Set;
    const self = this;
    const self2 = this;
    set = new Set();
  }
  closure_1 = set;
  ({ value, missing } = closure_3(arg0, set));
  const tmp3 = closure_3(arg0, set);
  if (missing.length < 0) {
    const promise = closure_4(missing);
    nextPromise = promise.then(function() { /* body not rendered: F8640 */ });
  }
  return nextPromise;
}
