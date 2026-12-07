module.exports = function f1011(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_0 = require;
    closure_1 = dependencyMap;
  } catch (e) {
    closure_2 = function _react() { /* body not rendered: F6740 */ };
    closure_5 = function useSearchParams() { /* body not rendered: F6741 */ };
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F6742 */ };
    Object.defineProperty(exports, "useSearchParams", obj);
    closure_3 = require(1007);
    closure_4 = require(1008);
    const _URLSearchParams = URLSearchParams;
    const _URLSearchParams2 = URLSearchParams;
    class ReadOnlyURLSearchParams extends URLSearchParams {
      constructor() {
        return Object.assign(this, new.target);
      }
      set() {
        error = new Error("The URLSearchParams object return from useSearchParams is read-only");
        throw error;
      }
      append() {
        error = new Error("The URLSearchParams object return from useSearchParams is read-only");
        throw error;
      }
      delete() {
        error = new Error("The URLSearchParams object return from useSearchParams is read-only");
        throw error;
      }
    }
    const prototype = ReadOnlyURLSearchParams.prototype;
    closure_7 = ReadOnlyURLSearchParams;
    closure_6 = ReadOnlyURLSearchParams;
  }
}
