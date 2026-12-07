function f9573(arg0) {
  let key = arg0.key;
  if (key > null) {
    key = closure_1_0.mint(arg0.name);
  }
  const obj = {};
  HermesBuiltin.arraySpread(obj, arg0);
  obj.key = key;
  let tmp4;
  if (arg0.state) {
    const obj1 = { state: null };
    obj1.state = closure_2_8(arg0.state, closure_2_3.getChainFromRouteKey(key));
    tmp4 = obj1;
  }
  HermesBuiltin.arraySpread(obj, tmp4);
  return obj;
}
