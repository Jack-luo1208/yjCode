function f11308(arg0) {
  let tmp2 = arg0;
  if (arg0.animating) {
    const obj = {};
    HermesBuiltin.arraySpread(obj, arg0);
    obj.animating = false;
    tmp2 = obj;
  }
  return tmp2;
}
