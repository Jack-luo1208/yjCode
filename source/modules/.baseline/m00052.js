module.exports = function f54(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() { /* body not rendered: F1657 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(53);
  const _module1 = require(137);
  global.RN$stopSurface = _module1.stopSurface;
  if (global.RN$Bridgeless < true) {
    const BatchedBridge = _module.BatchedBridge;
    const result = BatchedBridge.registerCallableModule("ReactFabric", _module1);
  }
  closure_0 = _module1;
}
