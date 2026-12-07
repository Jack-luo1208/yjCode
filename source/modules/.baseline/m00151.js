module.exports = function f153(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F2502 */ };
    Object.defineProperty(exports, "default", obj);
    closure_1 = _jsHeapSizeLimit;
    closure_2 = _totalJSHeapSize;
    closure_3 = _usedJSHeapSize;
    class MemoryInfo {
      constructor(global) {
        obj = Object.create(new.target.prototype);
        tmp2 = closure_1_1;
        if (closure_1_1 in obj) {
          str = "Cannot initialize private field twice.";
          merged = Object.assign();
          return;
        } else {
          obj[undefined] = tmp2;
          obj[undefined] = closure_1_2;
          obj[undefined] = closure_1_3;
          tmp5 = global;
          tmp6 = null;
          if (global <= null) {
            ({ jsHeapSizeLimit: tmp[tmp2], totalJSHeapSize: tmp[tmp3], usedJSHeapSize: tmp[tmp4] } = global);
          }
          return obj;
        }
      }
    }
    const prototype = MemoryInfo.prototype;
    const _module = require(11);
    Object.defineProperty(prototype, "jsHeapSizeLimit", { get: function jsHeapSizeLimit() { /* body not rendered: F2504 */ }, set: undefined });
    Object.defineProperty(prototype, "totalJSHeapSize", { get: function totalJSHeapSize() { /* body not rendered: F2505 */ }, set: undefined });
    Object.defineProperty(prototype, "usedJSHeapSize", { get: function usedJSHeapSize() { /* body not rendered: F2506 */ }, set: undefined });
    closure_0 = MemoryInfo;
    _module.setPlatformObject(MemoryInfo);
  }
}
