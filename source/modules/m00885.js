module.exports = function f887(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = {};
  Object.defineProperty(obj, "Group", { get: function Group() {

  return closure_0.Group;

}, set: undefined });
  Object.defineProperty(obj, "Screen", { get: function Screen() {

  return closure_0.Screen;

}, set: undefined });
  for (const key10015 in obj) {
    let tmp6 = key10015;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10015).get;
    let definePropertyResult1 = defineProperty(exports, key10015, obj1);
    continue;
  }
  closure_0 = require(886);
  const _module = require(887);
  closure_129_0 = _module;
  closure_129_1 = exports;
  const keys = Object.keys(_module);
  const item = keys.forEach(function() {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    const call = hasOwnProperty.call;
    const tmp3 = closure_1;
    if (!(tmp == call ? hasOwnProperty(arg0) : call(tmp3, arg0))) {
      const _Object2 = Object;
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10741 */ };
      Object.defineProperty(tmp3, arg0, obj);
    }
  }

});
  const _module1 = require(888);
  closure_130_0 = _module1;
  closure_130_1 = exports;
  const keys1 = Object.keys(_module1);
  const item1 = keys1.forEach(function() { /* body not rendered: F9243 */ });
}
