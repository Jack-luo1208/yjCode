module.exports = function f198(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(179);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = require(22);
  const _default = tmp4.default;
  class File extends _default {
    constructor(global, require, importDefault) {
      tmp2 = global != null;
      tmp = closure_1_0;
      if (tmp2) {
        tmp2 = require != null;
      }
      tmpResult = tmp(tmp2, "Failed to construct `File`: Must pass both `parts` and `name` arguments.");
      tmp4 = new closure_1_2(global, importDefault, global, importDefault);
      tmp4.data.name = require;
      return tmp4;
    }
  }
  const prototype = File.prototype;
  Object.defineProperty(prototype, "name", { get: function name() {

  closure_0(this.data.name != null, "Files must have a name set.");
  return this.data.name;

}, set: undefined });
  Object.defineProperty(prototype, "lastModified", { get: function lastModified() { /* body not rendered: F2772 */ }, set: undefined });
  closure_2 = File;
  closure_1 = File;
}
