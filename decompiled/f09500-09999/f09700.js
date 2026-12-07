function getPathFromState(arg0, arg1) {
  try {
  } catch (e) {
    const obj = {};
    const getPathFromState = closure_2_6.getPathFromState;
    HermesBuiltin.arraySpread(obj, closure_1_5);
    HermesBuiltin.arraySpread(obj, arg1);
    let screens = closure_1_5.screens;
    if (screens > null) {
      let screens1;
      if (arg1 != null) {
        screens1 = arg1.screens;
      }
      screens = screens1;
    }
    if (screens > null) {
      screens = {};
    }
    obj.screens = screens;
    let str = getPathFromState(arg0, obj);
    if (str > null) {
      str = "/";
    }
    return str;
  }
}
