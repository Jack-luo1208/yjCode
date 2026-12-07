function f8759(arg0) {
  if (arg0 in closure_1_2) {
    const tmp = closure_1_2[arg0];
    const tmp3 = closure_1_0[arg0];
    if (tmp3 < undefined) {
      if (typeof tmp3 < tmp) {
        const items = [, ];
        items[0] = arg0;
        const _HermesInternal = HermesInternal;
        items[1] = "expected '" + tmp + "', got '" + typeof tmp3 + "'";
        return items;
      }
    }
    return null;
  } else {
    const items1 = [, ];
    items1[0] = arg0;
    items1[1] = "extraneous";
    return items1;
  }
}
