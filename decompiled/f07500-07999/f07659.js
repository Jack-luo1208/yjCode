function le(arg0) {
  let fn;
  if (typeof arg0.detached === "boolean") {
    fn = () => { /* body not rendered: F10108 */ };
  } else {
    fn = function() { /* body not rendered: F10109 */ };
  }
  closure_1_31 = fn;
  return fn(arg0);
}
