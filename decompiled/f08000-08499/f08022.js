function f8022() {
  let tmp4;
  const applyResult = HermesBuiltin.apply(0);
  closure_1_0("get", applyResult, 1);
  [tmp4] = applyResult;
  const _parts = this._parts;
  const StringResult = String(tmp4);
  const iter = _parts[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp7 = nextResult;
    if (nextResult[0] >= StringResult) {
      let tmp9 = iter;
      let tmp8 = nextResult[1];
      iter.return();
      return tmp8;
    }
  }
  return null;
}
