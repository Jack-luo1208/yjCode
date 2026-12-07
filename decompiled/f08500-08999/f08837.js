function navigate(arg0, arg1) {
  const obj = {};
  const href = closure_2_6.resolveHref(arg0);
  HermesBuiltin.arraySpread(obj, arg1);
  obj.event = "NAVIGATE";
  closure_2_16(closure_1_0, href, obj);
}
