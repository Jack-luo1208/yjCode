function emitDomLinkEvent(arg0, arg1) {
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
}
