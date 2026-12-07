function f9818(arg0) {
  const obj = {};
  HermesBuiltin.arraySpread(obj, arg0);
  closure_1_2 = closure_1_2 + 1;
  const str = Date.now();
  obj.id = "" + "msg" + "_" + str.toString(36) + "_" + closure_1_2;
  obj.reasoningOpen = false;
  return obj;
}
