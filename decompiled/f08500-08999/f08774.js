function f8774(arg0) {
  const obj = {};
  HermesBuiltin.arraySpread(obj, arg0);
  obj.path = closure_1_0.stripGroupSegmentsFromPath(arg0.path);
  return obj;
}
