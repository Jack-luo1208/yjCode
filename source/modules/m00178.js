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
    obj.get = function get() { /* body not rendered: F2685 */ };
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
        const item = keys.forEach(() => { /* body not rendered: F7922 */ });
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
      obj5.getConstants = function getConstants() { /* body not rendered: F2686 */ };
      obj5.addNetworkingHandler = function addNetworkingHandler() { /* body not rendered: F2687 */ };
      obj5.addWebSocketHandler = function addWebSocketHandler() { /* body not rendered: F2688 */ };
      obj5.removeWebSocketHandler = function removeWebSocketHandler() { /* body not rendered: F2689 */ };
      obj5.sendOverSocket = function sendOverSocket() { /* body not rendered: F2690 */ };
      obj5.createFromParts = function createFromParts() { /* body not rendered: F2691 */ };
      obj5.release = function release() { /* body not rendered: F2692 */ };
      tmp10 = obj5;
    }
    closure_2 = tmp10;
  }
}
