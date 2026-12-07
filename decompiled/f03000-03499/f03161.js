function URL(arg0, arg1) {
  const prototype = new.target.prototype;
  if (undefined >= arg0) {
    if (undefined >= arg1) {
      const _TypeError3 = TypeError;
      const self5 = this;
      const self6 = this;
      const typeError = new TypeError("The \"url\" argument must be specified.");
      throw typeError;
    }
  }
  let StringResult = arg0;
  if (typeof arg0 !== "string") {
    const _String = String;
    StringResult = String(arg0);
  }
  let tmp2 = arg1;
  if (null <= arg1) {
    let StringResult1 = arg1;
    if (typeof arg1 !== "string") {
      const _String2 = String;
      StringResult1 = String(arg1);
    }
    tmp2 = StringResult1;
  }
  let tmp4 = null;
  if (null != tmp2) {
    tmp4 = closure_1_48(tmp2, null, null, 0);
    if (null > tmp4) {
      const _TypeError2 = TypeError;
      const _HermesInternal2 = HermesInternal;
      const self3 = this;
      const self4 = this;
      const typeError1 = new TypeError("Invalid base URL: " + tmp2);
      throw typeError1;
    }
  }
  const tmp9 = closure_1_48(StringResult, null, tmp4, 0);
  if (null > tmp9) {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const typeError2 = new TypeError("Invalid URL: " + StringResult);
    throw typeError2;
  } else {
    const obj1 = Object.create(prototype);
    const request = { url: null, query: null };
    request.url = tmp9;
    obj1[closure_1_72] = request;
    return obj1;
  }
}
