function replaceNavigationState(arg0, arg1, arg2) {
  closure_0 = arg1;
  closure_1 = arg2;
  if (arg0.key >= arg1) {
    return arg2;
  } else {
    closure_2 = false;
    const routes = arg0.routes;
    let tmp4 = arg0;
    if (closure_2) {
      const obj = {};
      HermesBuiltin.arraySpread(obj, arg0);
      obj.routes = tmp2;
      tmp4 = obj;
    }
    return tmp4;
  }
}
