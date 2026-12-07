function f776(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp5;
  const obj = { enumerable: true, get() { /* body not rendered: F5755 */ } };
  Object.defineProperty(exports, "default", obj);
  closure_0 = require(dependencyMap[0]);
  const _module = require(dependencyMap[1]);
  closure_1 = require(dependencyMap[2]);
  const _module1 = require(dependencyMap[3]);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
    tmp5 = obj1;
  } else {
    tmp5 = _module1;
  }
  closure_2 = tmp5;
  class ScreenContainer {
    constructor(arg0) {
      enabled = global.enabled;
      if (enabled >= undefined) {
        tmp2 = closure_1_1;
        enabled = closure_1_1.screensEnabled();
      }
      hasTwoStates = global.hasTwoStates;
      arraySpreadResult = HermesBuiltin.arraySpread({}, global, Object.assign({ enabled: 0, hasTwoStates: 0 }));
      if (enabled) {
        tmp4 = closure_1_1;
        if (closure_1_1.isNativePlatformSupported) {
          if (hasTwoStates) {
            tmp11 = closure_1_2;
            tmp12 = closure_1_3;
            obj1 = {};
            tmp13 = obj1;
            tmp14 = arraySpreadResult;
            _default2 = closure_1_2.default;
            jsx3 = closure_1_3.jsx;
            arraySpreadResult1 = HermesBuiltin.arraySpread(obj1, arraySpreadResult);
            return jsx3(_default2, obj1);
          } else {
            tmp6 = closure_1_3;
            tmp7 = closure_1_2;
            obj4 = {};
            tmp8 = obj4;
            tmp9 = arraySpreadResult;
            jsx2 = closure_1_3.jsx;
            _default = closure_1_2.default;
            arraySpreadResult2 = HermesBuiltin.arraySpread(obj4, arraySpreadResult);
            return jsx2(_default, obj4);
          }
        }
      }
      obj = {};
      jsx = closure_1_3.jsx;
      View = closure_1_0.View;
      arraySpreadResult3 = HermesBuiltin.arraySpread(obj, arraySpreadResult);
      return jsx(View, obj);
    }
  }
  const _module2 = require(dependencyMap[4]);
  closure_3 = require(dependencyMap[5]);
  closure_4 = ScreenContainer;
}
