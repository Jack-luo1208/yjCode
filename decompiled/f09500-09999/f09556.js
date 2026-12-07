function f9556(arg0, arg1) {
  const obj = {};
  HermesBuiltin.arraySpread(obj, arg0);
  obj.id = closure_1_0.eventSeq + arg1;
  return obj;
}
