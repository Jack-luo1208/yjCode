module.exports = function f398(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj3;
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() {

  return closure_0;

} };
  Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj1);
  const _module = require(59);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj5 = {};
    closure_129_1 = obj5;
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
      obj.get = function get() { /* body not rendered: F10389 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj5.default = _module;
    obj3 = obj5;
  } else {
    obj3 = _module;
  }
  closure_0 = { uiViewClassName: "RCTScrollContentView", bubblingEventTypes: {}, directEventTypes: {}, validAttributes: {} };
  closure_1 = obj3.get("RCTScrollContentView", () => {

  return closure_0;

});
}
