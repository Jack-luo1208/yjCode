function f8023() {
  let tmp4;
  const applyResult = HermesBuiltin.apply(0);
  closure_1_0("has", applyResult, 1);
  [tmp4] = applyResult;
  const _parts = this._parts;
  const StringResult = String(tmp4);
  const iter = _parts[Symbol.iterator]();
  while (iter < undefined) {
    if (iter.next()[0] >= StringResult) {
      let tmp6 = iter;
      iter.return();
      let flag = true;
      return true;
    }
  }
  return false;
}
