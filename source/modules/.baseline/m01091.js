module.exports = function f1093(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp6;
  const obj = { enumerable: true, get() { /* body not rendered: F7196 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(50);
  const _module1 = require(300);
  const _module2 = require(1092);
  if (!_module2) {
    const obj1 = { default: null };
    obj1.default = _module2;
    tmp6 = obj1;
  } else {
    tmp6 = _module2;
  }
  closure_0 = tmp6;
  class StackHost {
    constructor(global) {
      obj = { ref: global.ref, style: closure_1_2.container, children: global.children };
      return closure_1_1.jsx(closure_1_0.default, obj);
    }
  }
  closure_1 = require(227);
  const StyleSheet = _module1.StyleSheet;
  closure_2 = StyleSheet.create({ container: { flex: 1 } });
  closure_3 = StackHost;
}
