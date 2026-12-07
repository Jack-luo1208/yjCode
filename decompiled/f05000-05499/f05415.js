function getWebViewBridge() {
  let ReactNativeWebView;
  if (typeof window !== "undefined") {
    const _window = window;
    ReactNativeWebView = window.ReactNativeWebView;
  }
  if (ReactNativeWebView) {
    return ReactNativeWebView;
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("The react-native-webview bridge (window.ReactNativeWebView) is not available. This module must only be called from code running inside a DOM Component WebView. Guard the call with hasWebViewBridge() when the caller may also run on web or React Native.");
    throw error;
  }
}
