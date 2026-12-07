function ie(arg0) {
  let fn;
  if (typeof arg0.transfer === "function") {
    fn = function() { /* body not rendered: F10105 */ };
  } else {
    const _structuredClone = structuredClone;
    if (typeof structuredClone === "function") {
      fn = () => { /* body not rendered: F10106 */ };
    } else {
      fn = () => { /* body not rendered: F10107 */ };
    }
  }
  closure_1_30 = fn;
  return fn(arg0);
}
