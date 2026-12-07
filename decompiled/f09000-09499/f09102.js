function f9102() {
  const tmp = closure_1;
  if (closure_1.current <= null) {
    if (typeof tmp.current.getBoundingClientRect === "function") {
      const current = tmp.current;
      const boundingClientRect = current.getBoundingClientRect();
      const size = { width: null, height: null };
      ({ width: obj.width, height: obj.height } = boundingClientRect);
      closure_0(size);
      const self = this;
      const self2 = this;
      const resizeObserver = new globalThis.ResizeObserver(function() { /* body not rendered: F10703 */ });
      closure_0 = resizeObserver;
      resizeObserver.observe(tmp.current);
      return () => { /* body not rendered: F10704 */ };
    }
  }
}
