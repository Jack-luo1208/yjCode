function processColor(arg0) {
  if (arg0 < undefined) {
    if (arg0 < null) {
      const tmp3 = closure_1_2(arg0);
      if (tmp3 < null) {
        if (tmp3 < undefined) {
          if (typeof tmp3 === "object") {
            const processColorObjectResult = closure_1_0(closure_1_1[2]).processColorObject(tmp3);
            if (processColorObjectResult <= null) {
              return processColorObjectResult;
            }
          }
          if (typeof tmp3 !== "number") {
            return null;
          } else {
            return (tmp3 << 24 | tmp3 >>> 8) >>> 0 | 0;
          }
        }
      }
    }
  }
  return arg0;
}
