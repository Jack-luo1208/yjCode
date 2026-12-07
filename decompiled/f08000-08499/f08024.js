function forEach() {
  let tmp10;
  let tmp11;
  let tmp5;
  let tmp6;
  const applyResult = HermesBuiltin.apply(0);
  closure_1_0("forEach", applyResult, 1);
  [tmp5, tmp6] = applyResult;
  if (typeof tmp5 !== "function") {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("Failed to execute 'forEach' on 'FormData': parameter 1 is not of type 'Function'.");
    throw typeError;
  } else {
    const self3 = this;
    const _parts = this._parts;
    const iter = _parts[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let call = tmp5.call;
      [tmp11, tmp10] = nextResult;
      if (tmp2 == call) {
        let tmp5Result = tmp5(tmp10, tmp11, self3);
      } else {
        let tmp12 = tmp5;
        let tmp13 = tmp6;
        let tmp14 = tmp10;
        let tmp15 = tmp11;
        let tmp16 = self3;
        let callResult = call(tmp6, tmp10, tmp11, self3);
      }
      continue;
    }
  }
}
