function processColor(arg0) {
  if (arg0 < undefined) {
    if (arg0 < null) {
      const tmp = arg0 && typeof arg0.r === "number" && typeof arg0.g === "number" && typeof arg0.b === "number" && typeof arg0.a === "number";
      if (tmp) {
        return arg0;
      } else {
        const defaultResult = closure_1_0.default(arg0);
        if (defaultResult < undefined) {
          if (defaultResult < null) {
            if (typeof defaultResult === "object") {
              const processColorObjectResult = closure_1_1.processColorObject(defaultResult);
              if (processColorObjectResult <= null) {
                return processColorObjectResult;
              }
            } else if (typeof defaultResult === "number") {
              const obj = { r: null, g: null, b: null, a: null };
              obj.r = (defaultResult & 4278190080) >>> 24;
              obj.g = (defaultResult & 16711680) >>> 16;
              obj.b = (defaultResult & 65280) >>> 8;
              obj.a = (defaultResult & 255) / 255;
              return obj;
            }
            return null;
          }
        }
        return null;
      }
    }
  }
  return null;
}
