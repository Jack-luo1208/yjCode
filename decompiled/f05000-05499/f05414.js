function hasWebViewBridge() {
  let ReactNativeWebView;
  if (typeof window !== "undefined") {
    const _window = window;
    ReactNativeWebView = window.ReactNativeWebView;
  }
  return ReactNativeWebView != null;
}
