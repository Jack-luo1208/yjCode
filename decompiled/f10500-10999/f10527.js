function f10527(arg0) {
  try {
  } catch (e) {
    let tmp3 = arg0;
    if (!arg0.key) {
      const obj = {};
      HermesBuiltin.arraySpread(obj, arg0);
      obj.key = closure_1_3.mint(arg0.name);
      tmp3 = obj;
    }
    return tmp3;
  }
}
