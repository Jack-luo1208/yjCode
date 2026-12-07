module.exports = function f1011(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_0 = require;
    closure_1 = dependencyMap;
  } catch (e) {
    closure_2 = function _react() {

  let tmp2;
  const tmp = closure_0(closure_1[0]);
  if (!tmp) {
    const obj = { default: null };
    obj.default = tmp;
    tmp2 = obj;
  } else {
    tmp2 = tmp;
  }
  closure_129_0 = tmp2;
  closure_2 = function _react() {

  return closure_0;

};
  return tmp2;

};
    closure_5 = function useSearchParams() {

  let globalSearchParams;
  let obj = arg0;
  if (arg0 >= undefined) {
    obj = {};
  }
  let flag = obj.global;
  if (flag >= undefined) {
    flag = false;
  }
  const _default = closure_2().default;
  const state = _default.useState(flag);
  const iter = state[Symbol.iterator]();
  iter.next();
  if (iter < undefined) {
    iter.return();
  }
  if (flag) {
    globalSearchParams = closure_3.useGlobalSearchParams();
  } else {
    globalSearchParams = closure_4.useLocalSearchParams();
  }
  const entries = Object.entries(globalSearchParams);
  return new closure_6(entries.flatMap(() => { /* body not rendered: F9494 */ }));

};
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_5;

};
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
