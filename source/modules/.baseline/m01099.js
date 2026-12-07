module.exports = function f1101(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp6;
  const obj = { enumerable: true, get() { /* body not rendered: F7222 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(50);
  const _module1 = require(300);
  closure_0 = _module1;
  const _module2 = require(1100);
  if (!_module2) {
    const obj1 = { default: null };
    obj1.default = _module2;
    tmp6 = obj1;
  } else {
    tmp6 = _module2;
  }
  closure_1 = tmp6;
  class StackHeaderSubview {
    constructor(global) {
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
  closure_2 = require(227);
  closure_3 = StackHeaderSubview;
  const StyleSheet = _module1.StyleSheet;
  closure_4 = StyleSheet.create({ absoluteStartTop: { position: "absolute", start: 0, top: 0 } });
}
