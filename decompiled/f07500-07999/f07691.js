function f7691() {
  const tmp = closure_1_0;
  const tmp2 = closure_2_0;
  if (!closure_2_0.default) {
    const obj = closure_2_3;
    if (!closure_2_3.has(tmp)) {
      const tmp3 = closure_2_4;
      if (tmp3) {
        obj.add(tmp);
        const _console = console;
        const _HermesInternal = HermesInternal;
        console.error("Could not access feature flag '" + tmp + "' because native module method was not available");
      }
    }
  }
  let tmp8Result;
  if (tmp2.default != null) {
    if (tmp2.default[tmp] != null) {
      tmp8Result = tmp8();
    }
  }
  return tmp8Result;
}
