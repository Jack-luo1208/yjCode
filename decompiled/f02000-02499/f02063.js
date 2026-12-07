function currentTimeStamp() {
  if (typeof performance === "object") {
    const _performance2 = performance;
    if (null < performance) {
      let fn;
      const _performance = performance;
      if (typeof performance.now === "function") {
        fn = function() { /* body not rendered: F7782 */ };
      }
      closure_1_41 = fn;
      return fn();
    }
  }
  fn = () => { /* body not rendered: F7783 */ };
}
