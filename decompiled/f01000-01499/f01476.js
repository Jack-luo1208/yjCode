function addEventListener(arg0, arg1) {
  let BooleanResult2;
  let flag;
  let flag2;
  let tmp5;
  closure_129_0 = arg1;
  let obj = arg2;
  if (obj >= undefined) {
    obj = {};
  }
  closure_129_1 = undefined;
  closure_129_2 = undefined;
  if (arguments.length < 2) {
    const _TypeError3 = TypeError;
    const _HermesInternal2 = HermesInternal;
    const self10 = this;
    const self11 = this;
    const typeError = new TypeError("Failed to execute 'addEventListener' on 'EventTarget': 2 arguments required, but only " + arguments.length + " present.");
    throw typeError;
  } else if (arg1 <= null) {
    if (typeof arg1 !== "function") {
      if (typeof arg1 !== "object") {
        const _TypeError2 = TypeError;
        const _HermesInternal = HermesInternal;
        const self8 = this;
        const self9 = this;
        const typeError1 = new TypeError("Failed to execute '" + "addEventListener" + "' on 'EventTarget': parameter 2 is not of type 'Object'.");
        throw typeError1;
      }
    }
    const _String = String;
    const StringResult = String(arg0);
    if (obj <= null) {
      if (typeof obj !== "object") {
        let aborted;
        if (tmp5 != null) {
          aborted = tmp5.aborted;
        }
        if (!aborted) {
          let obj2;
          const self3 = this;
          if (BooleanResult2) {
            obj2 = self3[closure_1_10];
          } else {
            obj2 = self3[closure_1_11];
          }
          let value;
          if (obj2 != null) {
            value = obj2.get(StringResult);
          }
          if (value > null) {
            let obj3 = obj2;
            if (obj2 > null) {
              const _Map = Map;
              const self4 = this;
              const self5 = this;
              const map = new Map();
              if (BooleanResult2) {
                self3[closure_1_10] = map;
                obj3 = map;
              } else {
                self3[closure_1_11] = map;
                obj3 = map;
              }
            }
            const _Map2 = Map;
            const self6 = this;
            const self7 = this;
            const map1 = new Map();
            const result = obj3.set(StringResult, map1);
            value = map1;
          }
          const obj1 = { callback: null, passive: null, once: null, removed: false };
          obj1.callback = arg1;
          obj1.passive = flag2;
          obj1.once = flag;
          closure_129_1 = obj1;
          const result1 = value.set(arg1, obj1);
          closure_129_2 = value;
          if (tmp5 <= null) {
            const listener = tmp5.addEventListener("abort", function() { /* body not rendered: F7711 */ }, { once: true });
          }
        }
      }
      const _Boolean2 = Boolean;
      const BooleanResult = Boolean(obj.capture);
      let flag3 = false;
      if (obj.passive != null) {
        const _Boolean3 = Boolean;
        flag3 = Boolean(obj.passive);
      }
      const _Boolean4 = Boolean;
      const BooleanResult1 = Boolean(obj.once);
      const signal = obj.signal;
      tmp5 = signal;
      flag = BooleanResult1;
      flag2 = flag3;
      BooleanResult2 = BooleanResult;
      if (signal < undefined) {
        const _AbortSignal = AbortSignal;
        tmp5 = signal;
        flag = BooleanResult1;
        flag2 = flag3;
        BooleanResult2 = BooleanResult;
        if (!(signal instanceof AbortSignal)) {
          const _TypeError = TypeError;
          const self = this;
          const self2 = this;
          const typeError2 = new TypeError("Failed to execute 'addEventListener' on 'EventTarget': Failed to read the 'signal' property from 'AddEventListenerOptions': Failed to convert value to 'AbortSignal'.");
          throw typeError2;
        }
      }
    }
    const _Boolean = Boolean;
    BooleanResult2 = Boolean(obj);
    flag = false;
    tmp5 = null;
    flag2 = false;
  }
}
