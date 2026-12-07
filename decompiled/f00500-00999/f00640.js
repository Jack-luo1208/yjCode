function f640(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  closure_2 = function createNavigationContainerRef() { /* body not rendered: F5043 */ };
  const obj = {};
  Object.defineProperty(obj, "NOT_INITIALIZED_ERROR", { get: function NOT_INITIALIZED_ERROR() { /* body not rendered: F5044 */ }, set: undefined });
  Object.defineProperty(obj, "createNavigationContainerRef", { get: function createNavigationContainerRef() { /* body not rendered: F5045 */ }, set: undefined });
  for (const key10016 in obj) {
    let tmp2 = key10016;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10016).get;
    let definePropertyResult1 = defineProperty(exports, key10016, obj1);
    continue;
  }
  closure_0 = require(dependencyMap[0]);
  closure_1 = "The 'navigation' object hasn't been initialized yet. This might happen if you don't have a navigator mounted, or if the navigator hasn't finished mounting. In Expo Router, mount a navigator in a route layout before using navigation methods.";
}
