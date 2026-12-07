module.exports = function f1118(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp3;
  const obj = {};
  Object.defineProperty(obj, "Stack", { get: function Stack() { /* body not rendered: F7253 */ }, set: undefined });
  Object.defineProperty(obj, "default", { get: function default_() { /* body not rendered: F7254 */ }, set: undefined });
  for (const key10015 in obj) {
    let tmp5 = key10015;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10015).get;
    let definePropertyResult1 = defineProperty(exports, key10015, obj1);
    continue;
  }
  const _module = require(618);
  if (!_module) {
    const obj4 = { default: null };
    obj4.default = _module;
    tmp3 = obj4;
  } else {
    tmp3 = _module;
  }
  closure_0 = tmp3;
  const _module1 = require(952);
  ({ StackScreen: tmp3.default.Screen, StackHeader: tmp3.default.Header, StackTitle: tmp3.default.Title } = _module1);
  tmp3.default.Toolbar = require(957).StackToolbar;
  closure_1 = tmp3.default;
}
