function parseErrorStack(arg0) {
  if (arg0 > null) {
    return [];
  } else {
    const _Array = Array;
    let tmp4 = arg0;
    const obj = closure_1_1(closure_1_2[1]);
    if (!Array.isArray(arg0)) {
      let mapped;
      if (closure_1_0.HermesInternal) {
        mapped = closure_1_4(closure_1_3(arg0));
      } else {
        const parsed = obj.parse(arg0);
        mapped = parsed.map(function() { /* body not rendered: F7715 */ });
      }
      tmp4 = mapped;
    }
    return tmp4;
  }
}
