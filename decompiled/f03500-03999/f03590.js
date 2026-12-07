function validateStyles(arg0) {
  for (const key10006 in arg0) {
    let tmp2 = key10006;
    let tmp3 = closure_1_0;
    if (closure_1_0.isSupportedStyleProp(key10006)) {
      continue;
    } else {
      let _console = console;
      let _HermesInternal = HermesInternal;
      let errorResult = console.error("Style property '" + key10006 + "' is not supported by native animated module");
      continue;
    }
    continue;
  }
}
