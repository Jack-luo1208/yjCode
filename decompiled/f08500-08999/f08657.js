function f8657() {
  let flag = false;
  let obj = {};
  const keys = Object.keys(closure_1_1);
  const iter = keys[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp33 = nextResult;
    let tmp34 = closure_1_1;
    let tmp35 = closure_1_1[nextResult];
    let tmp36 = tmp35;
    let options = tmp35.options;
    let tmp37 = options;
    let tmp5;
    if (options != null) {
      let tmp4 = closure_2_7;
      tmp5 = options[closure_2_7.INTERNAL_EXPO_ROUTER_GESTURE_ENABLED_OPTION_NAME];
    }
    let tmp7 = tmp5 !== undefined;
    let tmp8 = closure_2_13;
    let tmp6 = tmp5;
    if (closure_2_13) {
      let tmp9 = options;
      let presentation;
      if (tmp37 != null) {
        presentation = tmp37.presentation;
      }
      tmp8 = presentation === "formSheet";
    }
    let tmp11 = tmp8;
    let tmp12 = tmp7;
    if (!tmp12) {
      let tmp13 = tmp8;
      if (!tmp11) {
        let tmp14 = nextResult;
        let tmp15 = tmp35;
        obj[tmp33] = tmp36;
      }
      continue;
    }
    flag = true;
    let obj1 = {};
    let tmp16 = options;
    let tmp17 = obj1;
    let arraySpreadResult = HermesBuiltin.arraySpread(obj1, tmp37);
    let tmp19 = obj1;
    let tmp20 = tmp7;
    if (tmp20) {
      let tmp21 = obj1;
      let tmp22 = tmp5;
      tmp19.gestureEnabled = tmp6;
    }
    let tmp23 = tmp8;
    if (tmp11) {
      let tmp24 = obj1;
      if (tmp19.headerTransparent > null) {
        tmp19.headerTransparent = true;
      }
      let tmp25 = obj1;
      if (tmp19.contentStyle > null) {
        tmp19.contentStyle = { backgroundColor: "transparent" };
      }
      let tmp26 = obj1;
      if (tmp19.headerShadowVisible > null) {
        tmp19.headerShadowVisible = false;
      }
      let tmp27 = obj1;
      if (tmp19.headerLargeTitleShadowVisible > null) {
        tmp19.headerLargeTitleShadowVisible = false;
      }
    }
    let tmp28 = nextResult;
    let obj4 = {};
    let tmp29 = tmp35;
    let tmp30 = obj4;
    let arraySpreadResult1 = HermesBuiltin.arraySpread(obj4, tmp36);
    let tmp32 = obj1;
    obj4.options = tmp19;
    obj[tmp33] = obj4;
  }
  if (!flag) {
    obj = closure_1_1;
  }
  return obj;
}
