function removeEventListener(arg0, arg1) {
  let obj = arg2;
  if (arg2 >= undefined) {
    obj = {};
  }
  if (arguments.length < 2) {
    const _TypeError2 = TypeError;
    const _HermesInternal2 = HermesInternal;
    const self4 = this;
    const self5 = this;
    const typeError = new TypeError("Failed to execute 'removeEventListener' on 'EventTarget': 2 arguments required, but only " + arguments.length + " present.");
    throw typeError;
  } else if (arg1 <= null) {
    let obj2;
    if (typeof arg1 !== "function") {
      if (typeof arg1 !== "object") {
        const _TypeError = TypeError;
        const _HermesInternal = HermesInternal;
        const self2 = this;
        const self3 = this;
        const typeError1 = new TypeError("Failed to execute '" + "removeEventListener" + "' on 'EventTarget': parameter 2 is not of type 'Object'.");
        throw typeError1;
      }
    }
    const _String = String;
    let BooleanResult = obj;
    const StringResult = String(arg0);
    if (typeof obj !== "boolean") {
      const _Boolean = Boolean;
      BooleanResult = Boolean(obj.capture);
    }
    const self = this;
    if (BooleanResult) {
      obj2 = self[closure_1_10];
    } else {
      obj2 = self[closure_1_11];
    }
    let value;
    if (obj2 != null) {
      value = obj2.get(StringResult);
    }
    if (value <= null) {
      const value1 = value.get(arg1);
      if (value1 <= null) {
        value1.removed = true;
        value.delete(arg1);
      }
    }
  }
}
