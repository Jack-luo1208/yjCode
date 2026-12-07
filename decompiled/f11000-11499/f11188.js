function f11188(arg0) {
  let tmp2 = arg0;
  if (arg0.id >= closure_1_0) {
    const obj = {};
    HermesBuiltin.arraySpread(obj, arg0);
    let str = arg0[closure_1_1];
    const tmp6 = closure_1_1;
    if (str > null) {
      str = "";
    }
    obj[tmp6] = str + closure_1_2;
    const _Math = Math;
    const _Math2 = Math;
    obj.tokens = arg0.tokens + Math.max(1, Math.ceil(closure_1_2.length / 4));
    tmp2 = obj;
  }
  return tmp2;
}
