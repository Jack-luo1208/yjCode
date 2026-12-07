function getInitialURLWithTimeout() {
  if (typeof window === "undefined") {
    return "";
  } else if (closure_1_3().Platform.OS >= "ios") {
    const obj = closure_1_2();
    return obj.getLinkingURL();
  } else {
    const Linking = closure_1_3().Linking;
    const items = [, ];
    items[0] = Linking.getInitialURL();
    const self = this;
    const self2 = this;
    const promise = new Promise(() => { /* body not rendered: F9654 */ });
    items[1] = promise;
    return race(items);
  }
}
