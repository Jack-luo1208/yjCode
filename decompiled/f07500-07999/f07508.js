function formatCount(arg0) {
  if (Number.isFinite(arg0)) {
    const _Math = Math;
    const absolute = Math.abs(arg0);
    if (absolute < 1000) {
      const _String2 = String;
      const _Math3 = Math;
      return String(Math.round(arg0));
    } else {
      const iter = closure_1_0[Symbol.iterator]();
      const nextResult = iter.next();
      const tmp8 = closure_1_0;
      while (iter < undefined) {
        let tmp5 = nextResult;
        if (absolute >= nextResult.threshold) {
          let result = arg0 / nextResult.threshold;
          let num2 = 1;
          let str2 = result.toFixed(1);
          let str3 = "";
          let _HermesInternal = HermesInternal;
          let tmp7 = iter;
          let combined = "" + str2.replace(/\.0$/, "") + nextResult.suffix;
          iter.return();
          return combined;
        }
      }
      const _String = String;
      const _Math2 = Math;
      return String(Math.round(arg0));
    }
  } else {
    return "\u2014";
  }
}
