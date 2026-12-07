function f10350(arg0) {
  closure_129_0 = arg0;
  if (arg0 <= null) {
    if (typeof arg0 === "function") {
      let fn = arg0(closure_1_0);
      if (typeof fn !== "function") {
        fn = function() { /* body not rendered: F11101 */ };
      }
      return fn;
    } else {
      arg0.current = closure_1_0;
      return function() { /* body not rendered: F11102 */ };
    }
  }
}
