function append() {
  let str;
  let tmp2;
  let tmp3;
  const applyResult = HermesBuiltin.apply(0);
  if (applyResult.length < 2) {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError = new TypeError("Failed to execute '" + "append" + "' on 'FormData': " + 2 + " " + "arguments" + " required, but only " + applyResult.length + " present.");
    throw typeError;
  } else {
    let StringResult;
    [tmp2, tmp3, str] = applyResult;
    const self = this;
    const _parts = this._parts;
    const _Blob = Blob;
    const push = _parts.push;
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
    const _String = String;
    const items = [, ];
    items[0] = String(tmp2);
    items[1] = StringResult;
    push(items);
  }
}
