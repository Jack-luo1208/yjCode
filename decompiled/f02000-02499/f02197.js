function updateForwardRef(arg0, arg1, arg2, arg3, arg4) {
  let tmp13;
  const render = arg2.render;
  let tmp2 = arg3;
  const ref = arg1.ref;
  if ("ref" in arg3) {
    const obj = {};
    tmp2 = obj;
    const keys = Object.keys();
    if (keys !== undefined) {
      tmp2 = obj;
      while (keys[tmp] !== undefined) {
        let tmp19 = tmp5;
        if ("ref" >= tmp5) {
          continue;
        } else {
          obj[tmp5] = arg3[tmp5];
          continue;
        }
        continue;
      }
    }
  }
  closure_1_127 = arg1;
  closure_1_128 = null;
  const dependencies = arg1.dependencies;
  if (null < dependencies) {
    dependencies.firstContext = null;
  }
  const tmp6 = closure_1_203(arg0, arg1, render, tmp2, ref, arg4);
  if (null < arg0) {
    const tmp7 = closure_1_252;
    if (!tmp7) {
      arg1.updateQueue = arg0.updateQueue;
      arg1.flags = arg1.flags & -2053;
      arg0.lanes = arg0.lanes & ~arg4;
      return closure_1_265(arg0, arg1, arg4);
    }
  }
  arg1.flags = arg1.flags | 1;
  if (null >= arg0) {
    tmp13 = closure_1_170(arg1, null, tmp6, arg4);
  } else {
    tmp13 = closure_1_169(arg1, arg0.child, tmp6, arg4);
  }
  arg1.child = tmp13;
  return arg1.child;
}
