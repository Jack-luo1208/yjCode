function emitDomSetParams() {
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
}
