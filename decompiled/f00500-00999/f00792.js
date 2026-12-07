function f792(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F5795 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  closure_0 = require(dependencyMap[1]);
  const _module1 = require(dependencyMap[2]);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
  }
  class FullWindowOverlay {
    constructor(arg0) {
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
  closure_1 = require(dependencyMap[3]);
  closure_2 = FullWindowOverlay;
}
