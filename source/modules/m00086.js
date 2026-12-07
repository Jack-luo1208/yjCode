module.exports = function f88(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  closure_0 = require(26);
  const _module = require(87);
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
    emit(global) {
      closure_2 = this;
      closure_1 = global;
      closure_0 = HermesBuiltin.apply(1);
      traceResult = closure_0.trace(() => {

  return "RCTDeviceEventEmitter.emit#" + closure_1;

}, () => { /* body not rendered: F7754 */ });
      return;
    }
  }
  closure_3 = RCTDeviceEventEmitterImpl;
  closure_2 = RCTDeviceEventEmitterImpl.prototype;
  const rCTDeviceEventEmitterImpl = new RCTDeviceEventEmitterImpl();
  Object.defineProperty(global, "__rctDeviceEventEmitter", { configurable: true, value: rCTDeviceEventEmitterImpl });
  closure_1 = rCTDeviceEventEmitterImpl;
}
