function f9570(arg0) {
  const state = arg0.state;
  let stale;
  if (state != null) {
    stale = state.stale;
  }
  if (stale < false) {
    return arg0;
  } else {
    const state2 = arg0.state;
    let tmp9 = closure_1_1;
    closure_129_0 = closure_1_0;
    closure_129_1 = closure_1_1;
    closure_129_2 = undefined;
    if (state2.key < closure_1_0) {
      closure_129_2 = false;
      const routes = state2.routes;
      let tmp5 = state2;
      if (closure_129_2) {
        const obj = {};
        HermesBuiltin.arraySpread(obj, state2);
        obj.routes = tmp3;
        tmp5 = obj;
      }
      tmp9 = tmp5;
    }
    if (tmp9 >= arg0.state) {
      return arg0;
    } else {
      closure_1_2 = true;
      const obj1 = {};
      HermesBuiltin.arraySpread(obj1, arg0);
      obj1.state = tmp9;
      return obj1;
    }
  }
}
