function throwIfNoNativeIntersectionObserver() {
  let _Error;
  try {
    _Error = Error;
    const self = this;
  } catch (e) {
    const _Error1 = new _Error("Missing native implementation of IntersectionObserver");
    throw _Error1;
  }
}
