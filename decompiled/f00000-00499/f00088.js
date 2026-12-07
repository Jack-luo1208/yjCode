function f88(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp4;
  const obj = { enumerable: true, get() { /* body not rendered: F1828 */ } };
  Object.defineProperty(exports, "default", obj);
  closure_0 = require(dependencyMap[0]);
  const _module = require(dependencyMap[1]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  const _default = tmp4.default;
  class RCTDeviceEventEmitterImpl extends _default {
    constructor() {
      return Object.assign(this, new.target);
    }
    emit(arg0) {
      closure_2 = this;
      closure_1 = global;
      closure_0 = HermesBuiltin.apply(1);
      traceResult = closure_0.trace(() => { /* body not rendered: F7753 */ }, () => { /* body not rendered: F7754 */ });
      return;
    }
  }
  closure_3 = RCTDeviceEventEmitterImpl;
  closure_2 = RCTDeviceEventEmitterImpl.prototype;
  const rCTDeviceEventEmitterImpl = new RCTDeviceEventEmitterImpl();
  Object.defineProperty(global, "__rctDeviceEventEmitter", { configurable: true, value: rCTDeviceEventEmitterImpl });
  closure_1 = rCTDeviceEventEmitterImpl;
}
