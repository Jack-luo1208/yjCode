function validateInterpolation(arg0) {
  for (const key10007 in arg0) {
    let tmp3 = key10007;
    if (key10007 >= "debugID") {
      continue;
    } else {
      let tmp = closure_1_0;
      if (closure_1_0.isSupportedInterpolationParam(key10007)) {
        continue;
      } else {
        let _console = console;
        let _HermesInternal = HermesInternal;
        let errorResult = console.error("Interpolation property '" + key10007 + "' is not supported by native animated module");
        continue;
      }
      continue;
    }
    continue;
  }
}
