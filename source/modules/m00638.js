module.exports = function f640(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_2 = function createNavigationContainerRef() {

  const items = [, , , , , , , , , , ];
  const applyArgumentsResult = HermesBuiltin.applyArguments(Object.keys(closure_0.CommonActions), 0);
  items[applyArgumentsResult] = "addListener";
  const sum = applyArgumentsResult + 1;
  items[sum] = "removeListener";
  const sum1 = sum + 1;
  items[sum1] = "dispatch";
  const sum2 = sum1 + 1;
  items[sum2] = "dispatchSync";
  const sum3 = sum2 + 1;
  items[sum3] = "isFocused";
  const sum4 = sum3 + 1;
  items[sum4] = "canGoBack";
  const sum5 = sum4 + 1;
  items[sum5] = "getRootState";
  const sum6 = sum5 + 1;
  items[sum6] = "getState";
  const sum7 = sum6 + 1;
  items[sum7] = "getParent";
  const sum8 = sum7 + 1;
  items[sum8] = "getCurrentRoute";
  items[sum8 + 1] = "getCurrentOptions";
  closure_0 = {};
  closure_1 = function removeListener() { /* body not rendered: F8693 */ };
  closure_2 = null;
  const obj = {};
  Object.defineProperty(obj, "current", { get: function current() {

  return closure_2;

}, set: function current() {
  var arg0;

  closure_129_0 = arg0;
  closure_2 = arg0;
  if (arg0 <= null) {
    const _Object = Object;
    const entries = Object.entries(closure_0);
    const item = entries.forEach(() => { /* body not rendered: F10518 */ });
  }

} });
  obj.isReady = function isReady() {

  try {
  } catch (e) {
    if (closure_2 > null) {
      return false;
    } else {
      return closure_2.isReady();
    }
  }

};
  HermesBuiltin.arraySpread(obj, items.reduce(function() { /* body not rendered: F8697 */ }, {}));
  return obj;

};
  const obj = {};
  Object.defineProperty(obj, "NOT_INITIALIZED_ERROR", { get: function NOT_INITIALIZED_ERROR() {

  return closure_1;

}, set: undefined });
  Object.defineProperty(obj, "createNavigationContainerRef", { get: function createNavigationContainerRef() {

  return closure_2;

}, set: undefined });
  for (const key10016 in obj) {
    let tmp2 = key10016;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10016).get;
    let definePropertyResult1 = defineProperty(exports, key10016, obj1);
    continue;
  }
  closure_0 = require(639);
  closure_1 = "The 'navigation' object hasn't been initialized yet. This might happen if you don't have a navigator mounted, or if the navigator hasn't finished mounting. In Expo Router, mount a navigator in a route layout before using navigation methods.";
}
