function forEach(arg0) {
  let arr = closure_1_4;
  if (!arr) {
    const _Map = Map;
    const _default = closure_1_1.default;
    let eventCounts = _default.getEventCounts();
    if (eventCounts > null) {
      eventCounts = [];
    }
    const self = this;
    const self2 = this;
    const _Map1 = new _Map(eventCounts);
    closure_1_4 = _Map1;
    closure_1_0.queueMicrotask(() => { /* body not rendered: F7840 */ });
    arr = _Map1;
  }
  return arr.forEach(arg0);
}
