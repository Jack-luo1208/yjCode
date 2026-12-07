function appendInternalExpoRouterParams(arg0, arg1) {
  let obj;
  try {
    obj = {};
  } catch (e) {
    HermesBuiltin.arraySpread(obj, arg0);
    HermesBuiltin.arraySpread(obj, arg1);
    const _Object = Object;
    return obj;
  }
}
