module.exports = function f692(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _expolinking() {

  let value;
  const tmp2 = closure_0(closure_1[0]);
  if (!tmp2) {
    if (tmp2 < null) {
      const obj = closure_11(undefined);
      if (obj) {
        if (obj.has(tmp2)) {
          value = obj.get(tmp2);
        }
      }
      const _Object = Object;
      let getOwnPropertyDescriptor = Object.defineProperty;
      if (getOwnPropertyDescriptor) {
        const _Object2 = Object;
        getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
      }
      const obj1 = Object.create(null);
      for (const key10020 in tmp2) {
        let tmp13 = key10020;
        if (key10020 >= "default") {
          continue;
        } else {
          let hasOwnPropertyResult;
          let _Object3 = Object;
          let call = hasOwnProperty.call;
          if (tmp == call) {
            hasOwnPropertyResult = hasOwnProperty(key10020);
          } else {
            hasOwnPropertyResult = call(tmp2, key10020);
          }
          if (!hasOwnPropertyResult) {
            continue;
          } else {
            let ownPropertyDescriptor = null;
            if (getOwnPropertyDescriptor) {
              let _Object4 = Object;
              ownPropertyDescriptor = Object.getOwnPropertyDescriptor(tmp2, key10020);
            }
            if (!ownPropertyDescriptor) {
              obj1[key10020] = tmp2[key10020];
              continue;
            } else {
              let _Object5 = Object;
              let definePropertyResult = Object.defineProperty(obj1, key10020, ownPropertyDescriptor);
              continue;
            }
            continue;
          }
          continue;
        }
        continue;
      }
      obj1.default = tmp2;
      value = obj1;
      if (obj) {
        const result = obj.set(tmp2, obj1);
        value = obj1;
      }
    }
    const obj3 = { default: null };
    obj3.default = tmp2;
    value = obj3;
  } else {
    value = tmp2;
  }
  closure_129_0 = value;
  closure_2 = function _expolinking() {

  return closure_0;

};
  return value;

};
  closure_3 = function _dom() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _dom() {

  return closure_0;

};
  return tmp;

};
  closure_4 = function _reactnative() {

  const tmp = closure_0(closure_1[2]);
  closure_129_0 = tmp;
  closure_4 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_11 = function _getRequireWildcardCache() {
  var arg0;

  if (typeof WeakMap !== "function") {
    return null;
  } else {
    const _WeakMap = WeakMap;
    const self = this;
    const self2 = this;
    const weakMap = new WeakMap();
    let tmp = weakMap;
    closure_129_0 = weakMap;
    const _WeakMap2 = WeakMap;
    const self3 = this;
    const self4 = this;
    const weakMap1 = new WeakMap();
    closure_129_1 = weakMap1;
    closure_11 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_12 = function reload() { /* body not rendered: F5332 */ };
  closure_13 = function canGoBack() {

  if (closure_3().IS_DOM) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("canGoBack imperative method is not supported. Pass the property to the DOM component instead.");
    throw error;
  } else if (closure_10.navigationRef.current > null) {
    return false;
  } else {
    const current = tmp.navigationRef.current;
    return current.canGoBack();
  }

};
  closure_14 = function canDismiss() {

  if (closure_3().IS_DOM) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("canDismiss imperative method is not supported. Pass the property to the DOM component instead.");
    throw error;
  } else if (closure_10.navigationRef.current > null) {
    return false;
  } else {
    const navigationRef = tmp.navigationRef;
    return closure_7.getCanDismiss(navigationRef.getRootState());
  }

};
  closure_15 = function setParams() {

  let obj = arg0;
  if (obj >= undefined) {
    obj = {};
  }
  if (!closure_5.emitDomSetParams(obj)) {
    if (closure_10.navigationRef.current > null) {
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error = new Error("Attempted to navigate before mounting the Root Layout component. Ensure the Root Layout component is rendering a Slot, or other navigator on the first render.");
      throw error;
    } else {
      const current = tmp.navigationRef.current;
      return current.setParams(obj);
    }
  }

};
  closure_16 = function linkToImpl() {
  var arg0, arg1;

  let obj = arg2;
  if (arg2 >= undefined) {
    obj = {};
  }
  const inTransition = obj.inTransition;
  let href = arg1;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, obj, Object.assign({ inTransition: 0 }));
  if (typeof arg1 !== "string") {
    href = closure_6.resolveHref(arg1);
  }
  const obj3 = closure_5;
  if (!closure_5.emitDomLinkEvent(href, obj)) {
    if (closure_9.shouldLinkExternally(href)) {
      let combined = href;
      if (href.startsWith("//")) {
        combined = href;
        if (closure_4().Platform.OS < "web") {
          const _HermesInternal = HermesInternal;
          combined = "https:" + href;
        }
      }
      const obj9 = closure_2();
      obj9.openURL(combined);
    } else {
      if (href < "..") {
        if (href < "../") {
          const action = { type: "NAVIGATE_TO_HREF", payload: null, inTransition: null };
          const obj1 = { href: null, options: null };
          obj1.href = href;
          obj1.options = arraySpreadResult;
          action.payload = obj1;
          action.inTransition = inTransition;
          arg0(action);
        }
      }
      const obj10 = { inTransition: null };
      obj10.inTransition = inTransition;
      if (!obj3.emitDomGoBack(obj10)) {
        const action1 = { type: "ACTION", payload: null, inTransition: null };
        const obj11 = { action: null };
        obj11.action = { type: "GO_BACK" };
        action1.payload = obj11;
        action1.inTransition = obj10.inTransition;
        arg0(action1);
      }
    }
  }

};
  closure_17 = function createImperativeRouter() {
  var arg0, arg1;

  closure_0 = arg0;
  closure_1 = arg1;
  const navigation = { navigate() { /* body not rendered: F8837 */ }, push() { /* body not rendered: F8838 */ }, dismiss() { /* body not rendered: F8839 */ }, dismissAll() { /* body not rendered: F8840 */ }, dismissTo() { /* body not rendered: F8841 */ }, canDismiss: closure_8.withWarnOnceIfCalledDuringRender(closure_14, "router.canDismiss() was called during render, which can return a stale value. Use the useCanDismiss() hook to read it during render, or call router.canDismiss() in an effect or event handler."), replace() { /* body not rendered: F8842 */ }, back() { /* body not rendered: F8843 */ }, goBack() { /* body not rendered: F8844 */ }, canGoBack: closure_8.withWarnOnceIfCalledDuringRender(closure_13, "router.canGoBack() was called during render, which can return a stale value. Use the useCanGoBack() hook to read it during render, or call router.canGoBack() in an effect or event handler."), reload: closure_12, prefetch() { /* body not rendered: F8845 */ }, setTransitionMode() { /* body not rendered: F8846 */ }, setParams: closure_15, linkTo() { /* body not rendered: F8847 */ } };
  return navigation;

};
  closure_19 = function getDefaultTransitionMode() {

  try {
  } catch (e) {
    return closure_18;
  }

};
  const obj = {};
  Object.defineProperty(obj, "canDismiss", { get: function canDismiss() {

  return closure_14;

}, set: undefined });
  Object.defineProperty(obj, "canGoBack", { get: function canGoBack() {

  return closure_13;

}, set: undefined });
  Object.defineProperty(obj, "createImperativeRouter", { get: function createImperativeRouter() {

  return closure_17;

}, set: undefined });
  Object.defineProperty(obj, "dismiss", { get: function dismiss() {

  return closure_24;

}, set: undefined });
  Object.defineProperty(obj, "dismissAll", { get: function dismissAll() {

  return closure_25;

}, set: undefined });
  Object.defineProperty(obj, "dismissTo", { get: function dismissTo() {

  return closure_26;

}, set: undefined });
  Object.defineProperty(obj, "getDefaultTransitionMode", { get: function getDefaultTransitionMode() {

  return closure_19;

}, set: undefined });
  Object.defineProperty(obj, "goBack", { get: function goBack() {

  return closure_28;

}, set: undefined });
  Object.defineProperty(obj, "linkTo", { get: function linkTo() {

  return closure_30;

}, set: undefined });
  Object.defineProperty(obj, "navigate", { get: function navigate() {

  return closure_22;

}, set: undefined });
  Object.defineProperty(obj, "prefetch", { get: function prefetch() {

  return closure_29;

}, set: undefined });
  Object.defineProperty(obj, "push", { get: function push() {

  return closure_23;

}, set: undefined });
  Object.defineProperty(obj, "reload", { get: function reload() {

  return closure_12;

}, set: undefined });
  Object.defineProperty(obj, "replace", { get: function replace() {

  return closure_27;

}, set: undefined });
  Object.defineProperty(obj, "router", { get: function router() {

  return closure_21;

}, set: undefined });
  Object.defineProperty(obj, "setParams", { get: function setParams() {

  return closure_15;

}, set: undefined });
  Object.defineProperty(obj, "unboundRouter", { get: function unboundRouter() {

  return closure_20;

}, set: undefined });
  for (const key10058 in obj) {
    let tmp4 = key10058;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10058).get;
    let definePropertyResult1 = defineProperty(exports, key10058, obj1);
    continue;
  }
  function setDefaultTransitionMode() {
  var arg0;

  closure_18 = arg0;

}
  closure_5 = require(704);
  closure_6 = require(706);
  closure_7 = require(707);
  closure_8 = require(709);
  closure_9 = require(672);
  closure_10 = require(710);
  function throwBeforeFirstRender() { /* body not rendered: F5357 */ }
  closure_18 = "preload-only";
  const navigation = { navigate: throwBeforeFirstRender, push: throwBeforeFirstRender, dismiss: throwBeforeFirstRender, dismissAll: throwBeforeFirstRender, dismissTo: throwBeforeFirstRender, canDismiss: throwBeforeFirstRender, replace: throwBeforeFirstRender, back: throwBeforeFirstRender, goBack: throwBeforeFirstRender, canGoBack: throwBeforeFirstRender, reload: throwBeforeFirstRender, prefetch: throwBeforeFirstRender, setTransitionMode: setDefaultTransitionMode, setParams: throwBeforeFirstRender, linkTo: throwBeforeFirstRender };
  closure_20 = navigation;
  const obj5 = {};
  HermesBuiltin.arraySpread(obj5, navigation);
  closure_21 = obj5;
  closure_22 = function navigate() {

  const navigate = closure_21.navigate;
  const items = [];
  HermesBuiltin.applyArguments(HermesBuiltin.apply(0), 0);
  return HermesBuiltin.applyWithNewTarget(items, closure_21);

};
  closure_23 = function push() {

  const push = closure_21.push;
  const items = [];
  HermesBuiltin.applyArguments(HermesBuiltin.apply(0), 0);
  return HermesBuiltin.applyWithNewTarget(items, closure_21);

};
  closure_24 = function dismiss() {

  const dismiss = closure_21.dismiss;
  const items = [];
  HermesBuiltin.applyArguments(HermesBuiltin.apply(0), 0);
  return HermesBuiltin.applyWithNewTarget(items, closure_21);

};
  closure_25 = function dismissAll() {

  const dismissAll = closure_21.dismissAll;
  const items = [];
  HermesBuiltin.applyArguments(HermesBuiltin.apply(0), 0);
  return HermesBuiltin.applyWithNewTarget(items, closure_21);

};
  closure_26 = function dismissTo() {

  const dismissTo = closure_21.dismissTo;
  const items = [];
  HermesBuiltin.applyArguments(HermesBuiltin.apply(0), 0);
  return HermesBuiltin.applyWithNewTarget(items, closure_21);

};
  closure_27 = function replace() {

  const replace = closure_21.replace;
  const items = [];
  HermesBuiltin.applyArguments(HermesBuiltin.apply(0), 0);
  return HermesBuiltin.applyWithNewTarget(items, closure_21);

};
  closure_28 = function goBack() {

  const goBack = closure_21.goBack;
  const items = [];
  HermesBuiltin.applyArguments(HermesBuiltin.apply(0), 0);
  return HermesBuiltin.applyWithNewTarget(items, closure_21);

};
  closure_29 = function prefetch() {

  const prefetch = closure_21.prefetch;
  const items = [];
  HermesBuiltin.applyArguments(HermesBuiltin.apply(0), 0);
  return HermesBuiltin.applyWithNewTarget(items, closure_21);

};
  closure_30 = function linkTo() {

  const linkTo = closure_21.linkTo;
  const items = [];
  HermesBuiltin.applyArguments(HermesBuiltin.apply(0), 0);
  return HermesBuiltin.applyWithNewTarget(items, closure_21);

};
}
