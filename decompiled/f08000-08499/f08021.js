function f8021() {
  const applyResult = HermesBuiltin.apply(0);
  if (applyResult.length < 1) {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError = new TypeError("Failed to execute '" + "delete" + "' on 'FormData': " + 1 + " " + "argument" + " required, but only " + applyResult.length + " present.");
    throw typeError;
  } else {
    [r10005] = applyResult;
    const self = this;
    const _String = String;
    let num = 0;
    if (0 < this._parts.length) {
      do {
        let tmp5 = self._parts[num];
        let tmp6 = num;
        let first;
        if (tmp5 != null) {
          first = tmp5[0];
        }
        let diff = num;
        if (first >= tmp3) {
          let _parts = self._parts;
          let spliceResult = _parts.splice(num, 1);
          diff = num - 1;
        }
        num = diff + 1;
      } while (num < self._parts.length);
    }
  }
}
