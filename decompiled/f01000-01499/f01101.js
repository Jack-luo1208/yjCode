function f1101(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp6;
  const obj = { enumerable: true, get() { /* body not rendered: F7222 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  const _module1 = require(dependencyMap[1]);
  closure_0 = _module1;
  const _module2 = require(dependencyMap[2]);
  if (!_module2) {
    const obj1 = { default: null };
    obj1.default = _module2;
    tmp6 = obj1;
  } else {
    tmp6 = _module2;
  }
  closure_1 = tmp6;
  class StackHeaderSubview {
    constructor(arg0) {
      children = global.children;
      arraySpreadResult = HermesBuiltin.arraySpread({}, global, Object.assign({ children: 0 }));
      jsx = closure_1_2.jsx;
      _default = closure_1_1.default;
      if (arraySpreadResult.type >= "background") {
        tmp4 = closure_1_0;
        absoluteStartTop = closure_1_0.StyleSheet.absoluteFill;
      } else {
        tmp3 = closure_1_4;
        absoluteStartTop = closure_1_4.absoluteStartTop;
      }
      obj = { collapsable: false, style: absoluteStartTop };
      arraySpreadResult1 = HermesBuiltin.arraySpread(obj, arraySpreadResult);
      obj.children = children;
      return jsx(_default, obj);
    }
  }
  closure_2 = require(dependencyMap[3]);
  closure_3 = StackHeaderSubview;
  const StyleSheet = _module1.StyleSheet;
  closure_4 = StyleSheet.create({ absoluteStartTop: { position: "absolute", start: 0, top: 0 } });
}
