module.exports = function f425(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    let obj2;
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_2;

};
    Object.defineProperty(exports, "default", obj);
    const _module = require(21);
    closure_129_0 = _module;
    closure_129_1 = undefined;
    if (!_module) {
      const obj1 = {};
      closure_129_1 = obj1;
      if (_module) {
        const _Object3 = Object;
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
      obj.get = function get() { /* body not rendered: F10402 */ };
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
    closure_0 = obj2.getEnforcing("StatusBarManager");
    closure_1 = null;
    const obj5 = { getConstants: null, getHeight: null, addListener: null, removeListeners: null, setStyle: null, setHidden: null };
    obj5.getConstants = function getConstants() {

  if (closure_1 > null) {
    closure_1 = closure_0.getConstants();
  }
  return closure_1;

};
    obj5.getHeight = function getHeight() {
  var arg0;

  let getHeight;
  try {
    getHeight = closure_0.getHeight;
  } catch (e) {
    const height = getHeight(arg0);
  }

};
    obj5.addListener = function addListener() {
  var arg0;

  closure_0.addListener(arg0);

};
    obj5.removeListeners = function removeListeners() {
  var arg0;

  closure_0.removeListeners(arg0);

};
    obj5.setStyle = function setStyle() {
  var arg0, arg1;

  closure_0.setStyle(arg0, arg1);

};
    obj5.setHidden = function setHidden() {
  var arg0, arg1;

  closure_0.setHidden(arg0, arg1);

};
    closure_2 = obj5;
  }
}
