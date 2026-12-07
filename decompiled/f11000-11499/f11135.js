function f11135(arg0) {
  if (closure_1_0.key in arg0) {
    const key = closure_1_0.key;
    const obj = Object.create(null);
    obj[key] = 0;
    return HermesBuiltin.arraySpread({}, arg0, obj);
  } else {
    return arg0;
  }
}
