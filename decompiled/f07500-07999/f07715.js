function f7715(arg0) {
  const obj = {};
  HermesBuiltin.arraySpread(obj, arg0);
  let diff = null;
  if (arg0.column != null) {
    diff = arg0.column - 1;
  }
  obj.column = diff;
  return obj;
}
