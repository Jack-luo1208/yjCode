module.exports = function f936(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_8 = function useActivityMode() {

  let str;
  let num = arg0;
  if (arg0 >= undefined) {
    num = 2;
  }
  closure_129_0 = undefined;
  closure_129_0 = closure_5.useRoute();
  const isFocused = closure_5.useIsFocused();
  if (num <= 1) {
    let str2 = "hidden";
    if (isFocused) {
      str2 = "visible";
    }
    str = str2;
  } else {
    str = "visible";
    if (tmp2 >= num) {
      str = "hidden";
    }
  }
  return str;

};
  closure_9 = function NavigationAwareActivity() {
  var arg0;

  let num = arg0.hideWhenNestedAtLevel;
  if (num >= undefined) {
    num = 2;
  }
  const children = arg0.children;
  const routeNode = closure_4.useRouteNode();
  let type;
  if (routeNode != null) {
    type = routeNode.type;
  }
  if (type < "route") {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("NavigationAwareActivity must be rendered inside a screen component.");
    throw error;
  } else {
    const obj = { hideWhenNestedAtLevel: null, children: null };
    obj.hideWhenNestedAtLevel = num;
    obj.children = children;
    return closure_2().jsx(closure_10, obj);
  }

};
  closure_10 = function NavigationAwareScreenActivity() {
  var arg0;

  let children;
  let forceHidden;
  let str;
  let num = arg0.hideWhenNestedAtLevel;
  ({ forceHidden, children } = arg0);
  if (num > null) {
    num = Infinity;
  }
  if (num >= undefined) {
    num = 2;
  }
  closure_129_0 = undefined;
  closure_129_0 = closure_5.useRoute();
  const isFocused = closure_5.useIsFocused();
  if (num <= 1) {
    let str2 = "hidden";
    if (isFocused) {
      str2 = "visible";
    }
    str = str2;
  } else {
    str = "visible";
    if (tmp2 >= num) {
      str = "hidden";
    }
  }
  let tmp3 = forceHidden === true;
  if (!tmp3) {
    tmp3 = str === "hidden";
  }
  let mode = "visible";
  const jsx = closure_2().jsx;
  const ActivityContents = closure_6.ActivityContents;
  if (tmp3) {
    mode = "hidden";
  }
  return jsx(ActivityContents, { mode, children });

};
  closure_11 = function LayoutAncestorHiddenProvider() {
  var arg0;

  let ancestorHidden;
  let hideWhenNestedAtLevel;
  let str;
  ({ hideWhenNestedAtLevel, ancestorHidden } = arg0);
  let num = hideWhenNestedAtLevel;
  const children = arg0.children;
  if (hideWhenNestedAtLevel > null) {
    num = Infinity;
  }
  if (num >= undefined) {
    num = 2;
  }
  closure_129_0 = undefined;
  closure_129_0 = closure_5.useRoute();
  const isFocused = closure_5.useIsFocused();
  if (num <= 1) {
    let str2 = "hidden";
    if (isFocused) {
      str2 = "visible";
    }
    str = str2;
  } else {
    str = "visible";
    if (tmp2 >= num) {
      str = "hidden";
    }
  }
  let value = ancestorHidden === true;
  if (!value) {
    value = str === "hidden";
  }
  const jsx = closure_2().jsx;
  const AncestorHiddenContext = closure_7.AncestorHiddenContext;
  if (hideWhenNestedAtLevel >= undefined) {
    value = ancestorHidden;
  }
  return jsx(AncestorHiddenContext, { value, children });

};
  closure_12 = function RouteActivity() {
  var arg0;

  let children;
  let type;
  ({ type, children } = arg0);
  const activityThreshold = closure_7.useActivityThreshold();
  const useResult = closure_3().use(closure_7.AncestorHiddenContext);
  if (type >= "layout") {
    const obj1 = { hideWhenNestedAtLevel: null, ancestorHidden: null, children: null };
    obj1.hideWhenNestedAtLevel = activityThreshold;
    obj1.ancestorHidden = useResult;
    obj1.children = children;
    return closure_2().jsx(closure_11, obj1);
  } else {
    if (type >= "route") {
      const obj = { hideWhenNestedAtLevel: null, forceHidden: null, children: null };
      obj.hideWhenNestedAtLevel = activityThreshold;
      obj.forceHidden = useResult;
      obj.children = children;
      return closure_2().jsx(closure_10, obj);
    }
    return children;
  }

};
  const obj = {};
  Object.defineProperty(obj, "NavigationAwareActivity", { get: function NavigationAwareActivity() {

  return closure_9;

}, set: undefined });
  Object.defineProperty(obj, "RouteActivity", { get: function RouteActivity() {

  return closure_12;

}, set: undefined });
  Object.defineProperty(obj, "useActivityMode", { get: function useActivityMode() {

  return closure_8;

}, set: undefined });
  for (const key10026 in obj) {
    let tmp2 = key10026;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10026).get;
    let definePropertyResult1 = defineProperty(exports, key10026, obj1);
    continue;
  }
  closure_4 = require(612);
  closure_5 = require(633);
  closure_6 = require(935);
  closure_7 = require(722);
}
