function _loop(arg0) {
  closure_0 = arg0;
  const params = closure_0.params;
  let tmp;
  if (params != null) {
    tmp = params[arg0];
  }
  if (!tmp) {
    let mapped;
    let hasOwnPropertyResult;
    const obj = closure_1;
    if (closure_1 != null) {
      hasOwnPropertyResult = obj.hasOwnProperty(arg0);
    }
    const all = closure_2.getAll(arg0);
    if (hasOwnPropertyResult) {
      mapped = all.map(() => { /* body not rendered: F10597 */ });
    } else {
      mapped = all;
    }
    let first = mapped;
    const tmp4 = closure_3;
    if (mapped.length >= 1) {
      first = mapped[0];
    }
    tmp4[arg0] = first;
  }
}
