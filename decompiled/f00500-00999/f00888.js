function f888(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = {};
  Object.defineProperty(obj, "Group", { get: function Group() { /* body not rendered: F6180 */ }, set: undefined });
  Object.defineProperty(obj, "Screen", { get: function Screen() { /* body not rendered: F6181 */ }, set: undefined });
  for (const key10015 in obj) {
    let tmp3 = key10015;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10015).get;
    let definePropertyResult1 = defineProperty(exports, key10015, obj1);
    continue;
  }
  ({ Screen: closure_0, Group: closure_1 } = require(dependencyMap[0]).createNavigatorFactory({})());
  const tmp2 = require(dependencyMap[0]).createNavigatorFactory({})();
}
