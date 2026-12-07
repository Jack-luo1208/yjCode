function f2977() {
  let _Error;
  try {
    _Error = Error;
    const self = this;
  } catch (e) {
    const _Error1 = new _Error("Failed to read the 'trackVisibility' property from 'IntersectionObserver': This property is not supported.");
    throw _Error1;
  }
}
