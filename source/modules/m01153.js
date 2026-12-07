module.exports = function f1155(global, require, importDefault, importAll, module, exports, dependencyMap) {
  exports.formatCount = function formatCount() {
  var arg0;

  if (Number.isFinite(arg0)) {
    const _Math = Math;
    const absolute = Math.abs(arg0);
    if (absolute < 1000) {
      const _String2 = String;
      const _Math3 = Math;
      return String(Math.round(arg0));
    } else {
      const iter = closure_0[Symbol.iterator]();
      const nextResult = iter.next();
      const tmp8 = closure_0;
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

};
  exports.formatExact = function formatExact() { /* body not rendered: F7509 */ };
  const items = [, , ];
  items[0] = { threshold: 1000000000, suffix: "B" };
  items[1] = { threshold: 1000000, suffix: "M" };
  items[2] = { threshold: 1000, suffix: "k" };
  closure_0 = items;
}
