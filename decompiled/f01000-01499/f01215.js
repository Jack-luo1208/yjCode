function _defineProperties(arg0, arg1) {
  let num = 0;
  if (0 < arg1.length) {
    while (true) {
      let tmp2 = arg1[num];
      let flag = tmp2.enumerable;
      let tmp3 = num;
      if (!flag) {
        flag = false;
      }
      tmp2.enumerable = flag;
      tmp2.configurable = true;
      if ("value" in tmp2) {
        tmp2.writable = true;
      }
      let key = tmp2.key;
      let StringResult = key;
      let _Object = Object;
      if (typeof key === "object") {
        StringResult = key;
        if (StringResult) {
          let _Symbol = Symbol;
          let tmp5 = key[Symbol.toPrimitive];
          if (undefined < tmp5) {
            let call = tmp5.call;
            let tmp6 = tmp == call ? tmp5("string") : call(key, "string");
            StringResult = tmp6;
            if (typeof tmp6 === "object") {
              break;
            }
          } else {
            let _String = String;
            StringResult = String(key);
          }
        }
      }
      let text = StringResult;
      if (typeof StringResult !== "symbol") {
        text = `${tmp4}`;
      }
      let definePropertyResult = defineProperty(arg0, text, tmp2);
      num = num + 1;
    }
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("@@toPrimitive must return a primitive value.");
    throw typeError;
  }
}
