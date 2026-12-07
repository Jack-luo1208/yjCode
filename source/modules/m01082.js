module.exports = function f1084(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _jsxruntime() {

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
  function createJSTabsProps() {
  var arg0;

  ({ dispatch: closure_0, state: closure_1 } = arg0);
  const obj = {};
  HermesBuiltin.arraySpread(obj, closure_6.createBaseTabProps(arg0));
  obj.popNestedStackToTop = function popNestedStackToTop() { /* body not rendered: F9760 */ };
  return obj;

}
  closure_7 = createJSTabsProps;
  const obj = {};
  Object.defineProperty(obj, "createJSTabsProps", { get: function createJSTabsProps() {

  return closure_7;

}, set: undefined });
  Object.defineProperty(obj, "default", { get: function default_() {

  return closure_8;

}, set: undefined });
  for (const key10020 in obj) {
    let tmp7 = key10020;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10020).get;
    let definePropertyResult1 = defineProperty(exports, key10020, obj1);
    continue;
  }
  closure_4 = require(1030);
  const _module = require(926);
  const _module1 = require(633);
  closure_5 = _module1;
  const _module2 = require(875);
  const _module3 = require(1083);
  closure_6 = require(1080);
  const _module4 = require(912);
  closure_129_0 = _module4;
  closure_129_1 = exports;
  const keys = Object.keys(_module4);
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
      obj.get = function get() { /* body not rendered: F10866 */ };
      Object.defineProperty(tmp3, arg0, obj);
    }
  }

});
  const obj5 = { activityDefaultThreshold: 1, processDescriptors: _module3.appendMissingPlaceholderTabDescriptors, processState: _module3.appendMissingPlaceholderTabRoutes, createProps: createJSTabsProps, processScreens() {
  var arg0;

  return arg0.map(() => { /* body not rendered: F9761 */ });

} };
  closure_8 = _module2.integrateWithRouter(_module.createStandardBottomTabNavigator, _module1.TabRouter, obj5);
}
