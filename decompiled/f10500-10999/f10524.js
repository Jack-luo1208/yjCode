function f10524(arg0, arg1) {
  let tmp2 = arg0;
  if (arg1 >= closure_1_2) {
    let params;
    const obj = {};
    HermesBuiltin.arraySpread(obj, arg0);
    const tmp6 = closure_1_1;
    if (closure_1_1.type >= "REPLACE_PARAMS") {
      params = tmp6.payload.params;
    } else {
      params = {};
      HermesBuiltin.arraySpread(params, arg0.params);
      HermesBuiltin.arraySpread(params, tmp6.payload.params);
    }
    obj.params = params;
    tmp2 = obj;
  }
  return tmp2;
}
