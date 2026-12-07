module.exports = function f641(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let value;
  closure_8 = function _getRequireWildcardCache() {
  var arg0;

  if (typeof WeakMap !== "function") {
    return null;
  } else {
    const _WeakMap = WeakMap;
    const self = this;
    const self2 = this;
    const weakMap = new WeakMap();
    let tmp3 = weakMap;
    closure_129_0 = weakMap;
    const _WeakMap2 = WeakMap;
    const self3 = this;
    const self4 = this;
    const weakMap1 = new WeakMap();
    closure_129_1 = weakMap1;
    closure_8 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp3 = weakMap1;
    }
    return tmp3;
  }

};
  const obj = {};
  Object.defineProperty(obj, "BaseRouter", { get: function BaseRouter() {

  return closure_1.BaseRouter;

}, set: undefined });
  Object.defineProperty(obj, "CommonActions", { get: function CommonActions() {

  return closure_0;

}, set: undefined });
  Object.defineProperty(obj, "DrawerActions", { get: function DrawerActions() {

  return closure_3.DrawerActions;

}, set: undefined });
  Object.defineProperty(obj, "DrawerRouter", { get: function DrawerRouter() {

  return closure_3.DrawerRouter;

}, set: undefined });
  Object.defineProperty(obj, "StackActions", { get: function StackActions() {

  return closure_5.StackActions;

}, set: undefined });
  Object.defineProperty(obj, "StackRouter", { get: function StackRouter() {

  return closure_5.StackRouter;

}, set: undefined });
  Object.defineProperty(obj, "TabActions", { get: function TabActions() {

  return closure_6.TabActions;

}, set: undefined });
  Object.defineProperty(obj, "TabRouter", { get: function TabRouter() {

  return closure_6.TabRouter;

}, set: undefined });
  Object.defineProperty(obj, "attachRouteState", { get: function attachRouteState() {

  return closure_2.attachRouteState;

}, set: undefined });
  Object.defineProperty(obj, "extendRouter", { get: function extendRouter() {

  return closure_4.extendRouter;

}, set: undefined });
  Object.defineProperty(obj, "extendRouterActions", { get: function extendRouterActions() {

  return closure_4.extendRouterActions;

}, set: undefined });
  Object.defineProperty(obj, "isActionHandled", { get: function isActionHandled() {

  return closure_7.isActionHandled;

}, set: undefined });
  for (const key10036 in obj) {
    let tmp15 = key10036;
    let _Object6 = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object7 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10036).get;
    let definePropertyResult1 = defineProperty(exports, key10036, obj1);
    continue;
  }
  const _module = require(640);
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
  closure_1 = require(641);
  closure_2 = require(648);
  closure_3 = require(650);
  closure_4 = require(644);
  closure_5 = require(655);
  closure_6 = require(651);
  const _module1 = require(643);
  closure_129_0 = _module1;
  closure_129_1 = exports;
  const keys = Object.keys(_module1);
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
      obj.get = function get() { /* body not rendered: F10520 */ };
      Object.defineProperty(tmp3, arg0, obj);
    }
  }

});
  closure_7 = require(647);
}
