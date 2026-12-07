module.exports = function f180(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
      obj.get = function get() { /* body not rendered: F10240 */ };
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
    const value = obj2.get("BlobModule");
    closure_0 = value;
    let tmp10 = null;
    closure_1 = null;
    if (value != tmp10) {
      const obj5 = { getConstants: null, addNetworkingHandler: null, addWebSocketHandler: null, removeWebSocketHandler: null, sendOverSocket: null, createFromParts: null, release: null };
      obj5.getConstants = function getConstants() {

  if (closure_1 > null) {
    closure_1 = closure_0.getConstants();
  }
  return closure_1;

};
      obj5.addNetworkingHandler = function addNetworkingHandler() {

  let addNetworkingHandler;
  try {
    addNetworkingHandler = closure_0.addNetworkingHandler;
  } catch (e) {
    addNetworkingHandler();
  }

};
      obj5.addWebSocketHandler = function addWebSocketHandler() {
  var arg0;

  closure_0.addWebSocketHandler(arg0);

};
      obj5.removeWebSocketHandler = function removeWebSocketHandler() {
  var arg0;

  const result = closure_0.removeWebSocketHandler(arg0);

};
      obj5.sendOverSocket = function sendOverSocket() {
  var arg0, arg1;

  closure_0.sendOverSocket(arg0, arg1);

};
      obj5.createFromParts = function createFromParts() {
  var arg0, arg1;

  const fromParts = closure_0.createFromParts(arg0, arg1);

};
      obj5.release = function release() {
  var arg0;

  closure_0.release(arg0);

};
      tmp10 = obj5;
    }
    closure_2 = tmp10;
  }
}
