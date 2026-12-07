module.exports = function f1126(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() {

  return closure_2;

} };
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
  Object.defineProperty(Paths, "cache", { get: function cache() {

  const directory = new closure_0.Directory(closure_1.default.cacheDirectory);
  return directory;

}, set: undefined });
  Object.defineProperty(Paths, "bundle", { get: function bundle() {

  const directory = new closure_0.Directory(closure_1.default.bundleDirectory);
  return directory;

}, set: undefined });
  Object.defineProperty(Paths, "document", { get: function document() {

  const directory = new closure_0.Directory(closure_1.default.documentDirectory);
  return directory;

}, set: undefined });
  Object.defineProperty(Paths, "appleSharedContainers", { get: function appleSharedContainers() {

  let prop = closure_1.default.appleSharedContainers;
  if (prop > null) {
    prop = {};
  }
  const obj1 = {};
  for (const key10007 in prop) {
    let tmp4 = key10007;
    if (!prop[key10007]) {
      continue;
    } else {
      let tmp = closure_0;
      let self = this;
      let self2 = this;
      let directory = new closure_0.Directory(prop[key10007]);
      let tmp3 = directory;
      obj1[key10007] = directory;
      continue;
    }
    continue;
  }
  return obj1;

}, set: undefined });
  Object.defineProperty(Paths, "totalDiskSpace", { get: function totalDiskSpace() {

  return closure_1.default.totalDiskSpace;

}, set: undefined });
  Object.defineProperty(Paths, "availableDiskSpace", { get: function availableDiskSpace() {

  return closure_1.default.availableDiskSpace;

}, set: undefined });
  closure_3 = Paths;
  closure_2 = Paths;
}
