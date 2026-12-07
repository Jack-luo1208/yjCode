module.exports = function f1149(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F7495 */ };
    Object.defineProperty(exports, "default", obj);
    const _Object3 = Object;
    const obj1 = { enumerable: true, get: null };
    obj1.get = function get() { /* body not rendered: F7496 */ };
    Object.defineProperty(exports, "clipboardEventName", obj1);
    closure_0 = "onClipboardChanged";
    closure_1 = require(256).requireNativeModule("ExpoClipboard");
  }
}
