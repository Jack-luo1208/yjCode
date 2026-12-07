function replayFunctionComponent(arg0, arg1, arg2, arg3, arg4, arg5) {
  closure_1_127 = arg1;
  closure_1_128 = null;
  const dependencies = arg1.dependencies;
  if (null < dependencies) {
    dependencies.firstContext = null;
  }
  arg1.updateQueue = null;
  closure_1_193 = arg1;
  let num = 0;
  while (true) {
    let tmp = closure_1_197;
    let tmp2 = num;
    if (closure_1_197) {
      closure_1_200 = null;
    }
    closure_1_199 = 0;
    closure_1_197 = false;
    if (25 <= num) {
      break;
    } else {
      closure_1_194 = null;
      closure_1_195 = null;
      if (null <= arg1.updateQueue) {
        let updateQueue = arg1.updateQueue;
        updateQueue.lastEffect = null;
        updateQueue.events = null;
        updateQueue.stores = null;
        if (null <= updateQueue.memoCache) {
          updateQueue.memoCache.index = 0;
        }
      }
      num = num + 1;
      let tmp3 = closure_1_3;
      let tmp4 = closure_1_241;
      closure_1_3.H = closure_1_241;
      let tmp5 = arg3(arg2, arg4);
      let tmp6 = closure_1_197;
      if (tmp6) {
        continue;
      } else {
        let tmp17;
        let tmp7 = arg0;
        let tmp8 = arg5;
        let tmp9 = closure_1_204;
        let tmp10 = closure_1_204(arg0);
        if (null < arg0) {
          let tmp11 = closure_1_252;
          if (!tmp11) {
            arg1.updateQueue = arg0.updateQueue;
            let num2 = -2053;
            arg1.flags = arg1.flags & -2053;
            arg0.lanes = arg0.lanes & ~arg5;
            let tmp12 = closure_1_265;
            return closure_1_265(arg0, arg1, arg5);
          }
        }
        arg1.flags = arg1.flags | 1;
        if (null >= arg0) {
          let tmp18 = closure_1_170;
          let tmp19 = arg1;
          let tmp20 = null;
          let tmp21 = tmp5;
          let tmp22 = arg5;
          tmp17 = closure_1_170(arg1, null, tmp5, arg5);
        } else {
          let tmp13 = closure_1_169;
          let tmp14 = arg1;
          let tmp15 = tmp5;
          let tmp16 = arg5;
          tmp17 = closure_1_169(arg1, arg0.child, tmp5, arg5);
        }
        arg1.child = tmp17;
        return arg1.child;
      }
    }
  }
  throw Error("Too many re-renders. React limits the number of renders to prevent an infinite loop.");
}
