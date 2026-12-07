function f8809() {
  const tmp2 = closure_1_6;
  if (closure_1_6.initialRouteName <= null) {
    if (closure_1_7.every(() => { /* body not rendered: F10601 */ })) {
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const error = new Error("Couldn't find a screen named '" + tmp2.initialRouteName + "' to use as 'initialRouteName'.");
      throw error;
    }
  }
  const tmp4 = closure_1_0(tmp2);
  if (closure_1_5 <= null) {
    const tmp5 = closure_1_5(tmp4);
    const obj = {};
    HermesBuiltin.arraySpread(obj, tmp4);
    HermesBuiltin.arraySpread(obj, tmp5);
    return obj;
  } else {
    return tmp4;
  }
}
