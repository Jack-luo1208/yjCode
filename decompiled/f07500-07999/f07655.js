function y(arg0) {
  let fn;
  if (typeof queueMicrotask === "function") {
    const _queueMicrotask = queueMicrotask;
    closure_12 = queueMicrotask;
    fn = queueMicrotask;
  } else {
    const self = this;
    const self2 = this;
    const tmp2 = new closure_3(function() { /* body not rendered: F10048 */ });
    closure_0 = tmp2;
    fn = function y() { /* body not rendered: F10093 */ };
    closure_12 = fn;
  }
  return fn(arg0);
}
