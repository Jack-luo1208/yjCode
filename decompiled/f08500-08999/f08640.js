function f8640(arg0) {
  let missing;
  let value;
  try {
  } catch (e) {
    let nextPromise;
    const _Set = Set;
    const items = [];
    HermesBuiltin.applyArguments(arg0, HermesBuiltin.applyArguments(closure_1_1, 0));
    const self = this;
    const self2 = this;
    const set = new Set(items);
    closure_129_0 = closure_1_0;
    closure_129_1 = set;
    ({ value, missing } = closure_2_3(closure_1_0, set));
    const tmp12 = closure_2_3(closure_1_0, set);
    if (missing.length < 0) {
      const promise = closure_2_4(missing);
      nextPromise = promise.then(function() { /* body not rendered: F8640 */ });
    }
    return nextPromise;
  }
}
