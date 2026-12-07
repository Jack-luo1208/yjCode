function ensureStateType(arg0, arg1) {
  if (arg0.type <= null) {
    return arg0;
  } else {
    const obj = {};
    HermesBuiltin.arraySpread(obj, arg0);
    obj.type = arg1;
    return obj;
  }
}
