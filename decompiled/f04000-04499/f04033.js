function getSizeWithHeaders(arg0, arg1, arg2, arg3) {
  closure_129_0 = arg0;
  closure_129_1 = arg2;
  const _default = closure_1_6.default;
  const sizeWithHeaders = _default.getSizeWithHeaders(arg0, arg1);
  if (typeof arg2 !== "function") {
    return sizeWithHeaders;
  } else {
    let fn = arg3;
    const _catch = sizeWithHeaders.then(function() { /* body not rendered: F8301 */ }).catch;
    const nextPromise = sizeWithHeaders.then(function() { /* body not rendered: F8301 */ });
    if (!arg3) {
      fn = function() { /* body not rendered: F8302 */ };
    }
    _catch(fn);
  }
}
