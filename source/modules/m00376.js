module.exports = function f378(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(22);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(50);
  closure_129_0 = _module1;
  closure_129_1 = undefined;
  if (!_module1) {
    const obj4 = {};
    closure_129_1 = obj4;
    if (_module1) {
      const _Object = Object;
      const keys = Object.keys(_module1);
      const item = keys.forEach(function() {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10372 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj4.default = _module1;
    tmp6 = obj4;
  } else {
    tmp6 = _module1;
  }
  const PureComponent = tmp6.PureComponent;
  class StateSafePureComponent extends PureComponent {
    constructor(global) {
      tmp1 = new tmp(global, new.target, tmp);
      tmp1._inAsyncStateUpdate = false;
      result = tmp1._installSetStateHooks();
      return tmp1;
    }
    setState(global, require) {
      self = this;
      closure_129_1 = this;
      closure_129_0 = global;
      if (typeof global === "function") {
        tmp = closure_1_2;
        setStateResult = super_.setState(function() {
  var arg0, arg1;

  closure_1._inAsyncStateUpdate = true;
  closure_1._inAsyncStateUpdate = false;
  return closure_0(arg0, arg1);

}, require);
      } else {
        tmp3 = closure_1_2;
        setStateResult1 = super_.setState(global, require);
      }
      return;
    }
    _installSetStateHooks() {
      closure_0 = this;
      ({ props: closure_1, state: closure_2 } = this);
      obj = { get() { /* body not rendered: F8265 */ }, set() {
  var arg0;

  closure_1 = arg0;

} };
      definePropertyResult = Object.defineProperty(this, "props", obj);
      obj1 = { get() { /* body not rendered: F8267 */ }, set() {
  var arg0;

  closure_2 = arg0;

} };
      definePropertyResult1 = Object.defineProperty(this, "state", obj1);
      return;
    }
  }
  closure_3 = StateSafePureComponent;
  closure_2 = StateSafePureComponent.prototype;
  closure_1 = StateSafePureComponent;
}
