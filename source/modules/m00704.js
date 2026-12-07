module.exports = function f706(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_1 = function emitDomSetParams() {

  let obj = arg0;
  if (arg0 >= undefined) {
    obj = {};
  }
  let flag = false;
  if (typeof globalThis.$$EXPO_INITIAL_PROPS !== "undefined") {
    flag = false;
    if (typeof globalThis.ReactNativeWebView !== "undefined") {
      const _window = window;
      const ReactNativeWebView2 = window.ReactNativeWebView;
      const _JSON = JSON;
      const obj1 = { type: null, data: null };
      obj1.type = tmp;
      obj1.data = { params: obj };
      ReactNativeWebView2.postMessage(JSON.stringify(obj1));
      flag = true;
    }
  }
  return flag;

};
  closure_2 = function emitDomDismiss() {
  var arg0, arg1;

  let flag = false;
  const obj = { count: arg0, options: arg1 };
  if (typeof globalThis.$$EXPO_INITIAL_PROPS !== "undefined") {
    flag = false;
    if (typeof globalThis.ReactNativeWebView !== "undefined") {
      const _window = window;
      const ReactNativeWebView2 = window.ReactNativeWebView;
      const _JSON = JSON;
      const obj1 = { type: null, data: null };
      obj1.type = tmp;
      obj1.data = obj;
      ReactNativeWebView2.postMessage(JSON.stringify(obj1));
      flag = true;
    }
  }
  return flag;

};
  closure_3 = function emitDomGoBack() {
  var arg0;

  let flag = false;
  const obj = { options: arg0 };
  if (typeof globalThis.$$EXPO_INITIAL_PROPS !== "undefined") {
    flag = false;
    if (typeof globalThis.ReactNativeWebView !== "undefined") {
      const _window = window;
      const ReactNativeWebView2 = window.ReactNativeWebView;
      const _JSON = JSON;
      const obj1 = { type: null, data: null };
      obj1.type = tmp;
      obj1.data = obj;
      ReactNativeWebView2.postMessage(JSON.stringify(obj1));
      flag = true;
    }
  }
  return flag;

};
  closure_4 = function emitDomDismissAll() {
  var arg0;

  let flag = false;
  const obj = { options: arg0 };
  if (typeof globalThis.$$EXPO_INITIAL_PROPS !== "undefined") {
    flag = false;
    if (typeof globalThis.ReactNativeWebView !== "undefined") {
      const _window = window;
      const ReactNativeWebView2 = window.ReactNativeWebView;
      const _JSON = JSON;
      const obj1 = { type: null, data: null };
      obj1.type = tmp;
      obj1.data = obj;
      ReactNativeWebView2.postMessage(JSON.stringify(obj1));
      flag = true;
    }
  }
  return flag;

};
  closure_5 = function emitDomLinkEvent() {
  var arg0, arg1;

  let flag = false;
  const obj = { href: arg0, options: arg1 };
  if (typeof globalThis.$$EXPO_INITIAL_PROPS !== "undefined") {
    flag = false;
    if (typeof globalThis.ReactNativeWebView !== "undefined") {
      const _window = window;
      const ReactNativeWebView2 = window.ReactNativeWebView;
      const _JSON = JSON;
      const obj1 = { type: null, data: null };
      obj1.type = tmp;
      obj1.data = obj;
      ReactNativeWebView2.postMessage(JSON.stringify(obj1));
      flag = true;
    }
  }
  return flag;

};
  const obj = {};
  Object.defineProperty(obj, "emitDomDismiss", { get: function emitDomDismiss() {

  return closure_2;

}, set: undefined });
  Object.defineProperty(obj, "emitDomDismissAll", { get: function emitDomDismissAll() {

  return closure_4;

}, set: undefined });
  Object.defineProperty(obj, "emitDomGoBack", { get: function emitDomGoBack() {

  return closure_3;

}, set: undefined });
  Object.defineProperty(obj, "emitDomLinkEvent", { get: function emitDomLinkEvent() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "emitDomSetParams", { get: function emitDomSetParams() {

  return closure_1;

}, set: undefined });
  for (const key10026 in obj) {
    let tmp3 = key10026;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10026).get;
    let definePropertyResult1 = defineProperty(exports, key10026, obj1);
    continue;
  }
  closure_0 = require(705);
}
