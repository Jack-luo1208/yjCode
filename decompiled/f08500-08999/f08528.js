function f8528() {
  const obj = closure_1_3;
  let fn = closure_1_0.release;
  if (fn > null) {
    fn = function() { /* body not rendered: F10456 */ };
  }
  obj.release = fn;
  return obj.retain();
}
