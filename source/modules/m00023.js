module.exports = function f25(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = global;
  function genModule() {
  var arg0, arg1;

  let arr;
  let obj;
  let tmp3;
  closure_0 = arg1;
  if (arg0) {
    [obj, tmp3, arr, , ] = arg0;
    let tmp6 = !obj.startsWith("RCT");
    const startsWithResult = obj.startsWith("RCT");
    const tmp4 = closure_2;
    if (tmp6) {
      tmp6 = !obj.startsWith("RK");
    }
    tmp4(tmp6, `Module name prefixes should've been stripped by the native side but wasn't for ${obj}`);
    if (!tmp3) {
      if (!arr) {
        const obj1 = { name: null };
        obj1.name = obj;
        return obj1;
      }
    }
    const obj5 = {};
    closure_4 = obj5;
    if (arr) {
      const item = arr.forEach(function() { /* body not rendered: F7694 */ });
    }
    const _Object = Object;
    const merged = Object.assign(obj5, tmp3);
    if (obj5.getConstants > null) {
      obj5.getConstants = function getConstants() {

  let frozen = closure_1;
  if (!frozen) {
    const _Object = Object;
    frozen = Object.freeze({});
  }
  return frozen;

};
    } else {
      const _console = console;
      const _HermesInternal = HermesInternal;
      console.warn("Unable to define method 'getConstants()' on NativeModule '" + obj + "'. NativeModule '" + obj + "' already has a constant or method called 'getConstants'. Please remove it.");
    }
    const obj6 = { name: null, module: null };
    obj6.name = obj;
    obj6.module = obj5;
    return obj6;
  } else {
    return null;
  }

}
  closure_3 = genModule;
  const obj = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "default", obj);
  closure_1 = require(24).default;
  const _module = require(22);
  closure_2 = _module;
  global.__fbGenNativeModule = genModule;
  let obj1 = {};
  closure_4 = obj1;
  if (global.nativeModuleProxy) {
    const nativeModuleProxy = global.nativeModuleProxy;
    closure_4 = nativeModuleProxy;
    obj1 = nativeModuleProxy;
  } else {
    const __fbBatchedBridgeConfig = global.__fbBatchedBridgeConfig;
    _module(__fbBatchedBridgeConfig, "__fbBatchedBridgeConfig is not set, cannot invoke native modules");
    closure_5 = require(9).default;
    const arr = __fbBatchedBridgeConfig.remoteModuleConfig || [];
    const item = arr.forEach(() => {
  var arg0, arg1;

  closure_0 = arg1;
  const tmp = closure_3(arg0, arg1);
  closure_1 = tmp;
  if (tmp) {
    if (tmp.module) {
      closure_4[tmp.name] = tmp.module;
    } else {
      const obj = { get: null };
      obj.get = function get() { /* body not rendered: F7698 */ };
      closure_5(closure_4, tmp.name, obj);
    }
  }

});
  }
  closure_6 = obj1;
}
