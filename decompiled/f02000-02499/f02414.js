function f2414() {
  const _default = closure_1_6.default;
  const simpleMemoryInfo = _default.getSimpleMemoryInfo();
  if (simpleMemoryInfo.hasOwnProperty("hermes_heapSize")) {
    const obj1 = { jsHeapSizeLimit: null, totalJSHeapSize: null, usedJSHeapSize: null };
    ({ hermes_heapSize: obj2.totalJSHeapSize, hermes_allocatedBytes: obj2.usedJSHeapSize } = simpleMemoryInfo);
    const self3 = this;
    const self4 = this;
    const _default1 = new closure_1_4.default(obj1);
    return _default1;
  } else {
    const self = this;
    const self2 = this;
    const _default2 = new closure_1_4.default();
    return _default2;
  }
}
