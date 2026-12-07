function f9267(arg0) {
  const obj = closure_1_0;
  let tmp2 = null;
  if (closure_1_0.generated) {
    const route = obj.loadRoute();
    let getNavOptions;
    if (route != null) {
      getNavOptions = route.getNavOptions;
    }
    tmp2 = getNavOptions;
  }
  let tmp2Result = tmp2;
  if (typeof tmp2 === "function") {
    tmp2Result = tmp2(arg0);
  }
  const tmp6 = closure_1_1;
  let tmp7 = closure_1_1;
  if (typeof closure_1_1 === "function") {
    let tmp6Result;
    if (tmp6 != null) {
      tmp6Result = tmp6(arg0);
    }
    tmp7 = tmp6Result;
  }
  const obj1 = {};
  HermesBuiltin.arraySpread(obj1, tmp2Result);
  HermesBuiltin.arraySpread(obj1, tmp7);
  if (obj.internal) {
    obj1.hidden = true;
  } else {
    const tmp11 = closure_1_2;
  }
  return obj1;
}
