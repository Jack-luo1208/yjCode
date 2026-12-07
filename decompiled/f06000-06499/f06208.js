function applyIconStates(arg0, arg1, arg2, arg3) {
  const tmp2 = arg1;
  if (tmp2) {
    let tmp3;
    if (typeof arg1 === "object") {
      tmp3 = arg1;
    }
    const tmp4 = arg3;
    if (tmp4) {
      let tmp5;
      let tmp8;
      if (typeof arg3 === "object") {
        tmp5 = arg3;
      }
      let tmp7;
      if (tmp3.default) {
        tmp7 = arg2(tmp3.default);
      }
      if (tmp3.selected) {
        tmp8 = arg2(tmp3.selected);
      } else if (tmp5.selected) {
        tmp8 = tmp7;
      }
      let tmp9 = tmp7;
      if (tmp9) {
        tmp9 = tmp7;
        if (tmp5.default) {
          const obj1 = {};
          HermesBuiltin.arraySpread(obj1, tmp7);
          obj1.renderingMode = tmp5.default;
          tmp9 = obj1;
        }
      }
      arg0.icon = tmp9;
      let _default2 = tmp5.selected;
      if (_default2 > null) {
        _default2 = tmp5.default;
      }
      let tmp15 = tmp8;
      if (tmp15) {
        tmp15 = tmp8;
        if (_default2) {
          const obj5 = {};
          HermesBuiltin.arraySpread(obj5, tmp8);
          obj5.renderingMode = _default2;
          tmp15 = obj5;
        }
      }
      arg0.selectedIcon = tmp15;
    }
    const obj6 = { default: null };
    obj6.default = arg3;
    tmp5 = obj6;
  }
  tmp3 = { default: arg1 };
}
