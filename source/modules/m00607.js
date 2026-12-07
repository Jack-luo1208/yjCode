module.exports = function f609(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj2;
  let tmp6;
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "SafeAreaView", obj);
  const _module = require(50);
  closure_0 = _module;
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj1 = {};
    closure_129_1 = obj1;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
      const item = keys.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10499 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj1.default = _module;
    obj2 = obj1;
  } else {
    obj2 = _module;
  }
  const _module1 = require(608);
  if (!_module1) {
    const obj5 = { default: null };
    obj5.default = _module1;
    tmp6 = obj5;
  } else {
    tmp6 = _module1;
  }
  closure_1 = tmp6;
  closure_2 = require(227);
  closure_3 = { top: "additive", left: "additive", bottom: "additive", right: "additive" };
  closure_4 = obj2.forwardRef(() => {
  var arg0, arg1;

  const edges = arg0.edges;
  closure_0 = edges;
  const items = [];
  items[0] = edges;
  const obj = {};
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ edges: 0 }));
  const memo = closure_0.useMemo(() => { /* body not rendered: F8623 */ }, items);
  const jsx = closure_2.jsx;
  const _default = closure_1.default;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  obj.edges = memo;
  obj.ref = arg1;
  return jsx(_default, obj);

});
}
