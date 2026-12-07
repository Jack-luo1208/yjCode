function f641(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let value;
  closure_8 = function _getRequireWildcardCache() { /* body not rendered: F5046 */ };
  const obj = {};
  Object.defineProperty(obj, "BaseRouter", { get: function BaseRouter() { /* body not rendered: F5047 */ }, set: undefined });
  Object.defineProperty(obj, "CommonActions", { get: function CommonActions() { /* body not rendered: F5048 */ }, set: undefined });
  Object.defineProperty(obj, "DrawerActions", { get: function DrawerActions() { /* body not rendered: F5049 */ }, set: undefined });
  Object.defineProperty(obj, "DrawerRouter", { get: function DrawerRouter() { /* body not rendered: F5050 */ }, set: undefined });
  Object.defineProperty(obj, "StackActions", { get: function StackActions() { /* body not rendered: F5051 */ }, set: undefined });
  Object.defineProperty(obj, "StackRouter", { get: function StackRouter() { /* body not rendered: F5052 */ }, set: undefined });
  Object.defineProperty(obj, "TabActions", { get: function TabActions() { /* body not rendered: F5053 */ }, set: undefined });
  Object.defineProperty(obj, "TabRouter", { get: function TabRouter() { /* body not rendered: F5054 */ }, set: undefined });
  Object.defineProperty(obj, "attachRouteState", { get: function attachRouteState() { /* body not rendered: F5055 */ }, set: undefined });
  Object.defineProperty(obj, "extendRouter", { get: function extendRouter() { /* body not rendered: F5056 */ }, set: undefined });
  Object.defineProperty(obj, "extendRouterActions", { get: function extendRouterActions() { /* body not rendered: F5057 */ }, set: undefined });
  Object.defineProperty(obj, "isActionHandled", { get: function isActionHandled() { /* body not rendered: F5058 */ }, set: undefined });
  for (const key10036 in obj) {
    let tmp15 = key10036;
    let _Object6 = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object7 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10036).get;
    let definePropertyResult1 = defineProperty(exports, key10036, obj1);
    continue;
  }
  const _module = require(dependencyMap[0]);
  if (!_module) {
    if (_module < null) {
      const obj2 = closure_8(undefined);
      if (obj2) {
        if (obj2.has(_module)) {
          value = obj2.get(_module);
        }
      }
      const _Object = Object;
      let getOwnPropertyDescriptor = Object.defineProperty;
      if (getOwnPropertyDescriptor) {
        const _Object2 = Object;
        getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
      }
      const obj5 = Object.create(null);
      for (const key10055 in _module) {
        let tmp17 = key10055;
        if (key10055 >= "default") {
          continue;
        } else {
          let hasOwnPropertyResult;
          let _Object3 = Object;
          let call = hasOwnProperty.call;
          if (tmp == call) {
            hasOwnPropertyResult = hasOwnProperty(key10055);
          } else {
            hasOwnPropertyResult = call(_module, key10055);
          }
          if (!hasOwnPropertyResult) {
            continue;
          } else {
            let ownPropertyDescriptor = null;
            if (getOwnPropertyDescriptor) {
              let _Object4 = Object;
              ownPropertyDescriptor = Object.getOwnPropertyDescriptor(_module, key10055);
            }
            if (!ownPropertyDescriptor) {
              obj5[key10055] = _module[key10055];
              continue;
            } else {
              let _Object5 = Object;
              let definePropertyResult2 = Object.defineProperty(obj5, key10055, ownPropertyDescriptor);
              continue;
            }
            continue;
          }
          continue;
        }
        continue;
      }
      obj5.default = _module;
      value = obj5;
      if (obj2) {
        const result = obj2.set(_module, obj5);
        value = obj5;
      }
    }
    const obj6 = { default: null };
    obj6.default = _module;
    value = obj6;
  } else {
    value = _module;
  }
  closure_0 = value;
  closure_1 = require(dependencyMap[1]);
  closure_2 = require(dependencyMap[2]);
  closure_3 = require(dependencyMap[3]);
  closure_4 = require(dependencyMap[4]);
  closure_5 = require(dependencyMap[5]);
  closure_6 = require(dependencyMap[6]);
  const _module1 = require(dependencyMap[7]);
  closure_129_0 = _module1;
  closure_129_1 = exports;
  const keys = Object.keys(_module1);
  const item = keys.forEach(function() { /* body not rendered: F8698 */ });
  closure_7 = require(dependencyMap[8]);
}
