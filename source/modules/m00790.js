module.exports = function f792(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() { /* body not rendered: F5795 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(50);
  closure_0 = require(300);
  const _module1 = require(791);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
  }
  class FullWindowOverlay {
    constructor(global) {
      windowDimensions = closure_1_0.useWindowDimensions();
      ({ width, height } = windowDimensions);
      warnResult = console.warn("Using FullWindowOverlay is only valid on iOS devices.");
      obj = {};
      jsx = closure_1_1.jsx;
      View = closure_1_0.View;
      arraySpreadResult = HermesBuiltin.arraySpread(obj, global);
      return jsx(View, obj);
    }
  }
  closure_1 = require(227);
  closure_2 = FullWindowOverlay;
}
