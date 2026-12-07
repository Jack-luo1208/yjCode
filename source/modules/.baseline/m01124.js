module.exports = function f1126(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() { /* body not rendered: F7296 */ } };
  Object.defineProperty(exports, "Paths", obj);
  closure_0 = require(1125);
  const _module = require(1126);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_1 = tmp4;
  const PathUtilities = require(1133).PathUtilities;
  class Paths extends PathUtilities {
    constructor() {
      return Object.assign(this, new.target);
    }
    static info() {
      applyResult = HermesBuiltin.apply(0);
      _default = closure_1_1.default;
      return _default.info(applyResult.join("/"));
    }
  }
  Object.defineProperty(Paths, "cache", { get: function cache() { /* body not rendered: F7298 */ }, set: undefined });
  Object.defineProperty(Paths, "bundle", { get: function bundle() { /* body not rendered: F7299 */ }, set: undefined });
  Object.defineProperty(Paths, "document", { get: function document() { /* body not rendered: F7300 */ }, set: undefined });
  Object.defineProperty(Paths, "appleSharedContainers", { get: function appleSharedContainers() { /* body not rendered: F7301 */ }, set: undefined });
  Object.defineProperty(Paths, "totalDiskSpace", { get: function totalDiskSpace() { /* body not rendered: F7302 */ }, set: undefined });
  Object.defineProperty(Paths, "availableDiskSpace", { get: function availableDiskSpace() { /* body not rendered: F7303 */ }, set: undefined });
  closure_3 = Paths;
  closure_2 = Paths;
}
