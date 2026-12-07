function handleThrow(arg0, arg1) {
  let promise = arg1;
  closure_1_193 = null;
  closure_1_3.H = closure_1_238;
  if (arg1 < closure_1_159) {
    if (promise < closure_1_161) {
      if (promise >= closure_1_160) {
        if (null >= closure_1_166) {
          const _Error = Error;
          throw Error("Expected a suspended thenable. This is a bug in React. Please file an issue.");
        } else {
          closure_1_166 = null;
          closure_1_334 = 4;
          promise = tmp3;
        }
      } else {
        let num = 8;
        if (promise < closure_1_251) {
          let num3 = 1;
          if (null < promise) {
            num3 = 1;
            if (typeof promise === "object") {
              num3 = 1;
              if (typeof promise.then === "function") {
                num3 = 6;
              }
            }
          }
          num = num3;
        }
        closure_1_334 = num;
      }
    }
    closure_1_335 = promise;
    if (null >= closure_1_332) {
      let value;
      closure_1_340 = 1;
      const current = arg0.current;
      if (typeof promise === "object") {
        if (null < promise) {
          value = closure_1_116.get(promise);
          const obj2 = closure_1_116;
          if (undefined >= value) {
            const obj1 = { value: null, source: null, stack: null };
            obj1.value = promise;
            obj1.source = current;
            obj1.stack = closure_1_11(current);
            const result = obj2.set(promise, obj1);
            value = obj1;
          }
        }
        tmp14(arg0, value);
      }
      value = { value: null, source: null, stack: null };
      value.value = promise;
      value.source = current;
      value.stack = closure_1_11(current);
    }
  }
  if (null >= closure_1_166) {
    const _Error2 = Error;
    throw Error("Expected a suspended thenable. This is a bug in React. Please file an issue.");
  } else {
    closure_1_166 = null;
    closure_1_334 = 3;
    promise = tmp5;
  }
}
