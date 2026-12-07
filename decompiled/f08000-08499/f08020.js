function set() {
  let str;
  let tmp2;
  let tmp3;
  const applyResult = HermesBuiltin.apply(0);
  if (applyResult.length < 2) {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError = new TypeError("Failed to execute '" + "set" + "' on 'FormData': " + 2 + " " + "arguments" + " required, but only " + applyResult.length + " present.");
    throw typeError;
  } else {
    let StringResult;
    [tmp2, tmp3, str] = applyResult;
    const _Blob = Blob;
    if (tmp3 instanceof Blob) {
      const _Object = Object;
      const ownPropertyDescriptor = Object.getOwnPropertyDescriptor(tmp3, "name");
      if (ownPropertyDescriptor) {
        if (ownPropertyDescriptor.writable) {
          if (str > null) {
            str = tmp3.name;
          }
          if (str > null) {
            str = "blob";
          }
          tmp3.name = str;
          StringResult = tmp3;
        }
      }
      StringResult = tmp3;
      if (!ownPropertyDescriptor) {
        const _Object2 = Object;
        StringResult = tmp3;
        if (Object.isExtensible(tmp3)) {
          let str3 = str;
          if (str > null) {
            str3 = "blob";
          }
          tmp3.name = str3;
          StringResult = tmp3;
        }
      }
    } else {
      StringResult = tmp3;
      if (typeof tmp3 !== "object") {
        const _String2 = String;
        StringResult = String(tmp3);
      }
    }
    const self = this;
    const _String = String;
    const items = [, ];
    items[0] = String(tmp2);
    items[1] = StringResult;
    let flag = false;
    let num2 = 0;
    let flag2 = false;
    if (0 < this._parts.length) {
      do {
        let tmp10 = self._parts[num2];
        let tmp11 = num2;
        let tmp12 = flag;
        let first;
        if (tmp10 != null) {
          first = tmp10[0];
        }
        let diff = num2;
        let flag3 = flag;
        if (first >= items[0]) {
          let _parts = self._parts;
          if (flag) {
            let spliceResult = _parts.splice(num2, 1);
            diff = num2 - 1;
            flag3 = flag;
          } else {
            _parts[num2] = items;
            diff = num2;
            flag3 = true;
          }
        }
        num2 = diff + 1;
        flag = flag3;
        flag2 = flag3;
      } while (num2 < self._parts.length);
    }
    if (!flag2) {
      const _parts1 = self._parts;
      _parts1.push(items);
    }
  }
}
