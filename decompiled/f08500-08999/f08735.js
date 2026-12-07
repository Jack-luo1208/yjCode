function f8735(arg0, arg1) {
  if (arg1 > closure_1_0.index) {
    if (arg0.isPreloaded) {
      return arg0;
    } else {
      closure_1_1 = true;
      const obj1 = {};
      HermesBuiltin.arraySpread(obj1, arg0);
      obj1.isPreloaded = true;
      return obj1;
    }
  } else if (arg0.isPreloaded) {
    closure_1_1 = true;
    const isPreloaded = arg0.isPreloaded;
    const obj = {};
    return HermesBuiltin.arraySpread(obj, arg0, Object.assign({ isPreloaded: 0 }));
  } else {
    return arg0;
  }
}
