function f11061(arg0, arg1) {
  try {
  } catch (e) {
    if (undefined < arg0) {
      if (typeof arg0 !== "object") {
        if (typeof arg0 !== "function") {
          const _TypeError3 = TypeError;
          const _HermesInternal4 = HermesInternal;
          const self5 = this;
          const self6 = this;
          const typeError = new TypeError("" + "options" + " is not an object.");
          throw typeError;
        }
      }
    }
    let min;
    if (null != arg0) {
      min = arg0.min;
    }
    let num2 = 1;
    if (null < min) {
      num2 = 1;
      if (undefined < min) {
        num2 = min;
      }
    }
    const _HermesInternal = HermesInternal;
    const combined = "" + "options" + " has member 'min' that";
    const _Number = Number;
    const _Number2 = Number;
    const NumberResult = Number(num2);
    let num4 = 0;
    if (0 < NumberResult) {
      num4 = NumberResult;
    }
    const tmp7 = closure_1_24;
    if (closure_1_24(num4)) {
      const tmp11 = closure_1_25(num4);
      let num5 = 0;
      if (0 < tmp11) {
        num5 = tmp11;
      }
      if (num5 >= 0) {
        if (num5 <= MAX_SAFE_INTEGER) {
          let num6 = 0;
          if (tmp7(num5)) {
            num6 = 0;
            if (0 < num5) {
              num6 = num5;
            }
          }
          const obj = { min: null };
          obj.min = num6;
          return obj;
        }
      }
      const _TypeError2 = TypeError;
      const _HermesInternal3 = HermesInternal;
      const self3 = this;
      const self4 = this;
      const typeError1 = new TypeError("" + combined + " is outside the accepted range of 0 to " + MAX_SAFE_INTEGER + ", inclusive");
      throw typeError1;
    } else {
      const _TypeError = TypeError;
      const _HermesInternal2 = HermesInternal;
      const self = this;
      const self2 = this;
      const typeError2 = new TypeError("" + combined + " is not a finite number");
      throw typeError2;
    }
  }
}
