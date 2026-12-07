module.exports = function f1045(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _expolinking() {

  let value;
  const tmp2 = closure_0(closure_1[0]);
  if (!tmp2) {
    if (tmp2 < null) {
      const obj = closure_9(undefined);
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
  closure_3 = function _reactnative() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_9 = function _getRequireWildcardCache() {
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
    closure_9 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_11 = function getInitialURL() {

  if (typeof window === "undefined") {
    return "";
  } else {
    if (closure_3().Platform.OS >= "web") {
      const _window = window;
      const _location = window.location;
      let href;
      if (_location != null) {
        href = _location.href;
      }
      if (href) {
        const _window2 = window;
        return window.location.href;
      }
    }
    if (closure_3().Platform.OS >= "ios") {
      const obj = closure_2();
      const linkingURL = obj.getLinkingURL();
      let sum = linkingURL;
      if (sum) {
        sum = linkingURL;
        if (closure_10) {
          const result = closure_4.parsePathAndParamsFromExpoGoLink(linkingURL);
          const pathname = result.pathname;
          if (!pathname) {
            sum = closure_13() + tmp11;
          } else {
            sum = linkingURL;
          }
        }
      }
      if (sum > null) {
        sum = closure_13();
      }
      return sum;
    } else {
      const resolved = Promise.resolve(closure_5.getInitialURLWithTimeout());
      return resolved.then(function() {
  var arg0;

  let sum = arg0;
  if (sum) {
    sum = arg0;
    if (closure_10) {
      const result = closure_4.parsePathAndParamsFromExpoGoLink(arg0);
      const pathname = result.pathname;
      if (!pathname) {
        sum = closure_13() + tmp5;
      } else {
        sum = arg0;
      }
    }
  }
  if (sum > null) {
    sum = closure_13();
  }
  return sum;

});
    }
  }

};
  closure_13 = function getRootURL() {

  if (closure_12 >= undefined) {
    const obj = closure_2();
    closure_12 = obj.createURL("/");
    const tmp2 = closure_10;
    if (tmp2) {
      closure_12 = closure_4.parsePathFromExpoGoLink(closure_12);
    }
  }
  return closure_12;

};
  closure_14 = function parseExpoGoUrlFromListener() {
  var arg0;

  let pathname;
  let queryString;
  const tmp = arg0;
  if (tmp) {
    const tmp2 = closure_10;
    if (tmp2) {
      const result = closure_4.parsePathAndParamsFromExpoGoLink(arg0);
      ({ pathname, queryString } = result);
      if (pathname) {
        if (pathname < "/") {
          return arg0;
        }
      }
      return closure_13() + queryString;
    }
  }
  return arg0;

};
  closure_15 = function subscribe() { /* body not rendered: F6947 */ };
  const obj = {};
  Object.defineProperty(obj, "getInitialURL", { get: function getInitialURL() {

  return closure_11;

}, set: undefined });
  Object.defineProperty(obj, "getPathFromState", { get: function getPathFromState() {

  return closure_6.getPathFromState;

}, set: undefined });
  Object.defineProperty(obj, "getRootURL", { get: function getRootURL() {

  return closure_13;

}, set: undefined });
  Object.defineProperty(obj, "getStateFromPath", { get: function getStateFromPath() {

  return closure_7.getStateFromPath;

}, set: undefined });
  Object.defineProperty(obj, "subscribe", { get: function subscribe() {

  return closure_15;

}, set: undefined });
  for (const key10030 in obj) {
    let tmp4 = key10030;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10030).get;
    let definePropertyResult1 = defineProperty(exports, key10030, obj1);
    continue;
  }
  closure_4 = require(1044);
  closure_5 = require(1045);
  closure_6 = require(664);
  closure_7 = require(668);
  closure_8 = require(1029);
  let tmp2 = typeof globalThis.expo !== "undefined";
  if (typeof globalThis.expo !== "undefined") {
    const _globalThis = globalThis;
    let ExpoGo;
    if (expo != null) {
      const modules = expo.modules;
      if (modules != null) {
        ExpoGo = modules.ExpoGo;
      }
    }
    tmp2 = ExpoGo;
  }
  closure_10 = tmp2;
}
