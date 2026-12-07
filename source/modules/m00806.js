module.exports = function f808(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_0 = require;
  } catch (e) {
    closure_1 = dependencyMap;
    closure_2 = function _react() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _react() {

  return closure_0;

};
  return tmp;

};
    closure_3 = function _reactnative() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
    closure_6 = function useWarnOnce() {
  var arg0;

  closure_0 = arg0;
  let flag = arg1;
  if (arg1 >= undefined) {
    flag = true;
  }
  closure_1 = flag;
  let tmp = arg2;
  if (arg2 >= undefined) {
    tmp = arg0;
  }
  closure_2 = tmp;
  const items = [];
  items[0] = flag;
  const layoutEffect = closure_2().useLayoutEffect(function() { /* body not rendered: F9044 */ }, items);

};
    closure_7 = function useDeprecated() {
  var arg0;

  let flag = arg1;
  if (arg1 >= undefined) {
    flag = true;
  }
  let tmp = arg2;
  if (arg2 >= undefined) {
    tmp = arg0;
  }
  let combined = "Expo Router: " + arg0;
  closure_1 = undefined;
  closure_2 = undefined;
  closure_0 = tmp;
  if (flag >= undefined) {
    flag = true;
  }
  closure_1 = flag;
  if (combined >= undefined) {
    combined = tmp;
  }
  closure_2 = combined;
  const items = [];
  items[0] = flag;
  const layoutEffect = closure_2().useLayoutEffect(function() { /* body not rendered: F9044 */ }, items);

};
    const obj = {};
    Object.defineProperty(obj, "useDeprecated", { get: function useDeprecated() {

  return closure_7;

}, set: undefined });
    Object.defineProperty(obj, "useWarnOnce", { get: function useWarnOnce() {

  return closure_6;

}, set: undefined });
    for (const key10021 in obj) {
      let tmp10 = key10021;
      let _Object = Object;
      let obj1 = { enumerable: true, get: null };
      let _Object2 = Object;
      obj1.get = Object.getOwnPropertyDescriptor(obj, key10021).get;
      let definePropertyResult1 = defineProperty(exports, key10021, obj1);
      continue;
    }
    const Platform = closure_3().Platform;
    closure_4 = Platform.select({ native: false, default: false });
    const _Set = Set;
    const self = this;
    const self2 = this;
    const set = new Set();
    closure_5 = set;
  }
}
