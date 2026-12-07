function f198(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp4;
  const obj = { enumerable: true, get() { /* body not rendered: F2769 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = require(dependencyMap[1]);
  const _default = tmp4.default;
  class File extends _default {
    constructor(arg0, arg1, arg2) {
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
  Object.defineProperty(prototype, "name", { get: function name() { /* body not rendered: F2771 */ }, set: undefined });
  Object.defineProperty(prototype, "lastModified", { get: function lastModified() { /* body not rendered: F2772 */ }, set: undefined });
  closure_2 = File;
  closure_1 = File;
}
