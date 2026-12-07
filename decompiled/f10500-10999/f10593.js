function f10593(arg0, arg1, arg2) {
  const obj = closure_3_3;
  if (closure_3_3.isDynamicPart(arg1)) {
    arg0.pos = arg0.pos + 1;
    let obj1 = arg0.matchedParams[arg1];
    const str = closure_1_1[(arg0.pos + 1) * 2];
    const result = obj.safelyDecodeURIComponent(str.replace(/\/$/, ""));
    const _Object = Object;
    const matchedParams = arg0.matchedParams;
    const _Object2 = Object;
    const assign2 = Object.assign;
    if (!obj1) {
      obj1 = {};
    }
    const obj5 = {};
    const obj6 = {};
    obj6[arg2] = result;
    obj5[arg1] = assign2(obj1, obj6);
    assign(matchedParams, obj5);
    return arg0;
  } else {
    return arg0;
  }
}
