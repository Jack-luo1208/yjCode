function getSize(arg0, arg1, arg2) {
  closure_129_0 = arg0;
  closure_129_1 = arg1;
  const _default = closure_1_6.default;
  const size = _default.getSize(arg0);
  if (typeof arg1 !== "function") {
    return size;
  } else {
    let fn = arg2;
    const _catch = size.then(function() { /* body not rendered: F8299 */ }).catch;
    const nextPromise = size.then(function() { /* body not rendered: F8299 */ });
    if (!arg2) {
      fn = function() { /* body not rendered: F8300 */ };
    }
    _catch(fn);
  }
}
