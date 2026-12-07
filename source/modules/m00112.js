module.exports = function f114(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    const _Object = Object;
  } catch (e) {
    let obj4;
    let obj6;
    let tmp14;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_2;

};
    Object.defineProperty(exports, "default", obj);
    const obj1 = { enumerable: true, get: null };
    obj1.get = function get() {

  return closure_0;

};
    Object.defineProperty(exports, "Commands", obj1);
    const _Object3 = Object;
    const obj11 = { enumerable: true, get: null };
    obj11.get = function get() {

  return closure_1;

};
    Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj11);
    const _module = require(59);
    closure_129_0 = _module;
    closure_129_1 = undefined;
    if (!_module) {
      const obj12 = {};
      closure_129_1 = obj12;
      if (_module) {
        const _Object4 = Object;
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
      obj.get = function get() { /* body not rendered: F10206 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
      }
      obj12.default = _module;
      obj4 = obj12;
    } else {
      obj4 = _module;
    }
    const _module1 = require(111);
    if (!_module1) {
      const obj13 = { default: null };
      obj13.default = _module1;
      obj6 = obj13;
    } else {
      obj6 = _module1;
    }
    const _module2 = require(113);
    if (!_module2) {
      const obj14 = { default: null };
      obj14.default = _module2;
      tmp14 = obj14;
    } else {
      tmp14 = _module2;
    }
    const obj15 = { supportedCommands: null };
    obj15.supportedCommands = ["focus", "blur", "setTextAndSelection"];
    closure_0 = obj6.default(obj15);
    const obj16 = { uiViewClassName: "RCTSinglelineTextInputView" };
    HermesBuiltin.arraySpread(obj16, tmp14.default);
    closure_1 = obj16;
    closure_2 = obj4.get("RCTSinglelineTextInputView", () => {

  return closure_1;

});
  }
}
