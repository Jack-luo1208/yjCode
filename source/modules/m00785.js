module.exports = function f787(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    class ScreenFooter {
      constructor(global) {
        obj = {};
        jsx = closure_1_1.jsx;
        _default = closure_1_0.default;
        arraySpreadResult = HermesBuiltin.arraySpread(obj, global);
        return jsx(_default, obj);
      }
    }
    closure_2 = ScreenFooter;
  } catch (e) {
    let tmp8;
    const _Object = Object;
    class ScreenFooter {
      constructor(global) {
        obj = {};
        jsx = closure_1_1.jsx;
        _default = closure_1_0.default;
        arraySpreadResult = HermesBuiltin.arraySpread(obj, global);
        return jsx(_default, obj);
      }
    }
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_3;

};
    Object.defineProperty(exports, "default", obj);
    exports.FooterComponent = function FooterComponent() {
  var arg0;

  const obj = { collapsable: false, children: arg0.children };
  return closure_1.jsx(closure_2, obj);

};
    const _module = require(50);
    const _module1 = require(786);
    if (!_module1) {
      const obj1 = { default: null };
      obj1.default = _module1;
      tmp8 = obj1;
    } else {
      tmp8 = _module1;
    }
    closure_0 = tmp8;
    closure_1 = require(227);
    closure_3 = ScreenFooter;
  }
}
