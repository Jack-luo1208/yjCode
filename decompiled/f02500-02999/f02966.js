function setUpIntersectionObserver() {
  const tmp = closure_1_3;
  if (!tmp) {
    closure_1_3 = true;
    closure_1_2.polyfillGlobal("IntersectionObserver", () => { /* body not rendered: F7998 */ });
    closure_1_2.polyfillGlobal("IntersectionObserverEntry", () => { /* body not rendered: F7999 */ });
  }
}
