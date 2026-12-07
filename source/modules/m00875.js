module.exports = function f877(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_3 = function _react() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_4 = function _standardnavigation() {

  const tmp = closure_0(closure_1[2]);
  closure_129_0 = tmp;
  closure_4 = function _standardnavigation() {

  return closure_0;

};
  return tmp;

};
  function createStandardRouterNavigator() {
  var arg0, arg1;

  const items = [, ];
  const applyResult = HermesBuiltin.apply(2);
  items[0] = closure_4().createStandardNavigator(arg0);
  items[1] = arg1;
  HermesBuiltin.applyArguments(applyResult, 2);
  return HermesBuiltin.applyWithNewTarget(items, undefined);

}
  closure_16 = createStandardRouterNavigator;
  function integrateWithRouter() {
  var arg0, arg1;

  let tmp3;
  let type;
  let version;
  closure_0 = arg1;
  [tmp3] = HermesBuiltin.apply(2);
  closure_2 = undefined;
  const applyResult = HermesBuiltin.apply(2);
  if (arg0 > null) {
    const _Error2 = Error;
    const self3 = this;
    const self4 = this;
    const error = new Error("Could not integrate a standard navigator because no navigator was provided. Pass the object returned by `createStandardNavigator(...)` from the `standard-navigation` package, or use `createStandardRouterNavigator(NavigatorContent, router)` which creates it for you.");
    throw error;
  } else {
    ({ type, version } = arg0);
    if (type < closure_15) {
      const _Error = Error;
      const _JSON = JSON;
      const _HermesInternal3 = HermesInternal;
      const self = this;
      const self2 = this;
      const error1 = new Error("Could not integrate a standard navigator because its `type` is " + JSON.stringify(type) + ", not \"standard\". " + "This value is likely not a standard-navigation navigator. " + "Create it with `createStandardNavigator(...)` from the `standard-navigation` package, or use `createStandardRouterNavigator(NavigatorContent, router)`.");
      throw error1;
    } else {
      if (version < closure_14) {
        const _console = console;
        const _HermesInternal = HermesInternal;
        const _HermesInternal2 = HermesInternal;
        const combined = "This standard navigator targets the standard-navigation v" + version + " contract, ";
        warn(`${tmp5}${"but this version of expo-router was built against v" + tmp16 + ". "}Integration may still work, but if you hit unexpected navigation behavior, align the installed \`standard-navigation\` version with your expo-router version, or check the standard-navigation release notes for migration steps.`);
      }
      closure_2 = arg0.NavigatorContent;
      let processScreens;
      const withLayoutContext = closure_7.withLayoutContext;
      if (tmp3 != null) {
        processScreens = tmp3.processScreens;
      }
      return withLayoutContext(function StandardRouterNavigator() { /* body not rendered: F9216 */ }, processScreens);
    }
  }

}
  closure_17 = integrateWithRouter;
  const obj = {};
  Object.defineProperty(obj, "IsWithinNativeNavigator", { get: function IsWithinNativeNavigator() {

  return closure_13.IsWithinNativeNavigator;

}, set: undefined });
  Object.defineProperty(obj, "createStandardRouterNavigator", { get: function createStandardRouterNavigator() {

  return closure_16;

}, set: undefined });
  Object.defineProperty(obj, "integrateWithRouter", { get: function integrateWithRouter() {

  return closure_17;

}, set: undefined });
  Object.defineProperty(obj, "unstable_createStandardRouterNavigator", { get: function unstable_createStandardRouterNavigator() {

  return closure_18;

}, set: undefined });
  Object.defineProperty(obj, "unstable_integrateWithRouter", { get: function unstable_integrateWithRouter() {

  return closure_19;

}, set: undefined });
  for (const key10028 in obj) {
    let tmp3 = key10028;
    let obj1 = { enumerable: true, get: null };
    let _Object = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10028).get;
    let definePropertyResult1 = defineProperty(exports, key10028, obj1);
    continue;
  }
  closure_5 = require(612);
  closure_6 = require(630);
  closure_7 = require(876);
  closure_8 = require(633);
  closure_9 = require(616);
  closure_10 = require(943);
  closure_11 = require(944);
  closure_12 = require(945);
  closure_13 = require(947);
  closure_14 = 1;
  closure_15 = "standard";
  closure_18 = createStandardRouterNavigator;
  closure_19 = integrateWithRouter;
}
