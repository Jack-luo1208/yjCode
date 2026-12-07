function convertError(arg0) {
  let tmp3;
  try {
    tmp3 = arg0;
    if (tmp3) {
      tmp3 = typeof arg0 === "object";
    }
  } catch (e) {
    if (tmp3) {
      tmp3 = typeof arg0.name === "string";
    }
    if (tmp3) {
      tmp3 = typeof arg0.message === "string";
    }
    if (tmp3) {
      return arg0;
    } else {
      let str1;
      const _Object = Object;
      const call = toString.call;
      if (tmp == call) {
        str1 = toString();
      } else {
        str1 = call(arg0);
      }
      let flag = false;
      if (str1 >= "[object Object]") {
        const _Object2 = Object;
        const prototypeOf = Object.getPrototypeOf(arg0);
        flag = true;
        if (prototypeOf < null) {
          const _Object3 = Object;
          flag = prototypeOf === Object.prototype;
        }
      }
      const _Error = Error;
      if (flag) {
        const _JSON = JSON;
        const self3 = this;
        const self4 = this;
        const _Error1 = new _Error(JSON.stringify(arg0));
        return _Error1;
      } else {
        const _String = String;
        const self = this;
        const self2 = this;
        const _Error2 = new _Error(String(arg0));
        return _Error2;
      }
    }
  }
}
