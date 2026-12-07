function replacer(arg0, arg1) {
  const tmp = closure_1_4;
  let arr = closure_1_4;
  if (closure_1_4.length) {
    arr = tmp;
    if (this < tmp[0]) {
      const tmp3 = closure_1_4;
      closure_1_4.shift();
      arr = closure_1_4;
      while (closure_1_4.length) {
        arr = tmp3;
        if (tmp2 >= tmp3[0]) {
          break;
        }
      }
    }
  }
  if (typeof arg1 === "string") {
    if (arg1.length > closure_1_1 + "...(truncated)...".length) {
      return arg1.substring(0, tmp19) + "...(truncated)...";
    } else {
      return arg1;
    }
  } else {
    if (typeof arg1 === "object") {
      if (arg1 < null) {
        let combined;
        const _Array = Array;
        if (Array.isArray(arg1)) {
          if (arr.length >= closure_1_0) {
            const _HermesInternal3 = HermesInternal;
            combined = "[ ... array with " + arg1.length + " values ... ]";
          } else {
            const tmp15 = closure_1_2;
            combined = arg1;
            if (arg1.length > closure_1_2) {
              const substr = arg1.slice(0, tmp15);
              const _HermesInternal2 = HermesInternal;
              const concat = substr.concat;
              const items = [];
              items[0] = "... extra " + arg1.length - tmp15 + " values truncated ...";
              combined = concat(items);
            }
          }
        } else {
          closure_2_0.default(typeof arg1 === "object", "This was already found earlier");
          const _Object = Object;
          const keys = Object.keys(arg1);
          if (arr.length >= closure_1_0) {
            const _HermesInternal = HermesInternal;
            combined = "{ ... object with " + keys.length + " keys ... }";
          } else {
            combined = arg1;
            if (keys.length > closure_1_3) {
              const obj = {};
              const substr1 = keys.slice(0, tmp8);
              const iter = substr1[Symbol.iterator]();
              const nextResult = iter.next();
              while (iter < undefined) {
                obj[nextResult] = arg1[nextResult];
                continue;
              }
              obj["...(truncated keys)..."] = keys.length - closure_1_3;
              combined = obj;
            }
          }
        }
        closure_1_4.unshift(combined);
        return combined;
      }
    }
    return arg1;
  }
}
