function f11137(arg0) {
  const obj = {};
  HermesBuiltin.arraySpread(obj, arg0);
  const obj1 = {};
  const key = closure_2_0.key;
  HermesBuiltin.arraySpread(obj1, arg0[closure_2_0.key]);
  HermesBuiltin.arraySpread(obj1, closure_1_0);
  obj[key] = obj1;
  return obj;
}
