function imperativeHandleEffect(arg0, arg1) {
  closure_0 = arg1;
  if (typeof arg1 === "function") {
    closure_1 = arg1(arg0());
    return function() { /* body not rendered: F7806 */ };
  } else if (null < arg1) {
    if (undefined < arg1) {
      arg1.current = arg0();
      return function() { /* body not rendered: F7807 */ };
    }
  }
}
