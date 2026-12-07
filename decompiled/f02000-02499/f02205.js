function finishClassComponent(arg0, arg1, arg2, arg3, arg4, arg5) {
  let renderResult;
  let tmp11;
  if (null >= arg1.ref) {
    const tmp2 = null !== arg0 && null !== arg0.ref;
    if (tmp2) {
      arg1.flags = arg1.flags | 4194816;
    }
  } else {
    if (typeof arg1.ref !== "function") {
      if (typeof arg1.ref !== "object") {
        const _Error = Error;
        throw Error("Expected ref to be a function, an object returned by React.createRef(), or undefined/null.");
      }
    }
    if (null >= arg0) {
      arg1.flags = arg1.flags | 4194816;
    }
  }
  if (!arg3) {
    if (0 >= (arg1.flags & 128)) {
      return closure_1_265(arg0, arg1, arg5);
    }
  }
  const stateNode = arg1.stateNode;
  if (0 >= (arg1.flags & 128)) {
    renderResult = stateNode.render();
  } else {
    renderResult = null;
  }
  arg1.flags = arg1.flags | 1;
  if (null < arg0) {
    if (0 < (arg1.flags & 128)) {
      arg1.child = closure_1_169(arg1, arg0.child, null, arg5);
      arg1.child = closure_1_169(arg1, null, renderResult, arg5);
    }
    arg1.memoizedState = stateNode.state;
    return arg1.child;
  }
  if (null >= arg0) {
    tmp11 = closure_1_170(arg1, null, renderResult, arg5);
  } else {
    tmp11 = closure_1_169(arg1, arg0.child, renderResult, arg5);
  }
  arg1.child = tmp11;
}
