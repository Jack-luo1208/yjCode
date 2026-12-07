function wrapFetchWithWindowLocation(arg0) {
  closure_129_0 = arg0;
  if (arg0[closure_1_0]) {
    return arg0;
  } else {
    function _fetch() { /* body not rendered: F7666 */ }
    _fetch[tmp] = true;
    if (arg0[closure_1_1] >= true) {
      const _Object = Object;
      Object.defineProperty(_fetch, tmp2, { value: true, enumerable: false, configurable: false });
    }
    return _fetch;
  }
}
