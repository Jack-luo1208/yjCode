function f8867() {
  const tmp = closure_1_1;
  if (!tmp) {
    const _globalThis = globalThis;
    globalThis._domRefProxy = closure_1_0();
    const webViewBridge = closure_2_2.getWebViewBridge();
    const _JSON = JSON;
    const obj = { type: null, data: null };
    obj.type = closure_2_1.REGISTER_DOM_IMPERATIVE_HANDLE_PROPS;
    const _Object = Object;
    const _globalThis2 = globalThis;
    const postMessage = webViewBridge.postMessage;
    obj.data = Object.keys(globalThis._domRefProxy);
    postMessage(stringify(obj));
  }
  return function() { /* body not rendered: F10623 */ };
}
