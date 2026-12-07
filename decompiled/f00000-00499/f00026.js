function f26(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F1431 */ };
    Object.defineProperty(exports, "default", obj);
    const self = this;
    const self2 = this;
    const _default = new require(dependencyMap[0]).default();
    const _Object3 = Object;
    const obj1 = { configurable: true, value: null };
    obj1.value = _default;
    Object.defineProperty(global, "__fbBatchedBridge", obj1);
    closure_0 = _default;
  }
}
