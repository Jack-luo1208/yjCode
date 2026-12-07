function setUpResizeObserver() {
  const tmp = closure_1_3;
  if (!tmp) {
    closure_1_3 = true;
    closure_1_2.polyfillGlobal("ResizeObserver", () => { /* body not rendered: F8012 */ });
    closure_1_2.polyfillGlobal("ResizeObserverEntry", function() { /* body not rendered: F8013 */ });
    closure_1_2.polyfillGlobal("ResizeObserverSize", function() { /* body not rendered: F8014 */ });
  }
}
