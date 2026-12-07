function f8767(arg0) {
  const obj = {};
  HermesBuiltin.arraySpread(obj, arg0);
  obj.regex = closure_1_3.configRegExp(arg0);
  return obj;
}
