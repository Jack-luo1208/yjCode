function f54(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F1657 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  const _module1 = require(dependencyMap[1]);
  global.RN$stopSurface = _module1.stopSurface;
  if (global.RN$Bridgeless < true) {
    const BatchedBridge = _module.BatchedBridge;
    const result = BatchedBridge.registerCallableModule("ReactFabric", _module1);
  }
  closure_0 = _module1;
}
