function getInitialURL() {
  if (typeof window === "undefined") {
    return "";
  } else {
    if (closure_1_3().Platform.OS >= "web") {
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
    if (closure_1_3().Platform.OS >= "ios") {
      const obj = closure_1_2();
      const linkingURL = obj.getLinkingURL();
      let sum = linkingURL;
      if (sum) {
        sum = linkingURL;
        if (closure_1_10) {
          const result = closure_1_4.parsePathAndParamsFromExpoGoLink(linkingURL);
          const pathname = result.pathname;
          if (!pathname) {
            sum = closure_1_13() + tmp11;
          } else {
            sum = linkingURL;
          }
        }
      }
      if (sum > null) {
        sum = closure_1_13();
      }
      return sum;
    } else {
      const resolved = Promise.resolve(closure_1_5.getInitialURLWithTimeout());
      return resolved.then(function() { /* body not rendered: F9647 */ });
    }
  }
}
