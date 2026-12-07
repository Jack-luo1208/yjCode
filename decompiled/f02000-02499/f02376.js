function onChange(arg0, arg1, arg2) {
  let flag = arg2;
  const tmp = arg0 && arg0.stateNode;
  if (tmp) {
    const fabricUIManager = closure_1_1.fabricUIManager;
    let flag2 = flag;
    const setIsJSResponder = fabricUIManager.setIsJSResponder;
    const node = arg0.stateNode.node;
    if (!flag) {
      flag2 = false;
    }
    setIsJSResponder(node, false, flag2);
  }
  const tmp4 = arg1 && arg1.stateNode;
  if (tmp4) {
    const fabricUIManager2 = closure_1_1.fabricUIManager;
    const setIsJSResponder2 = fabricUIManager2.setIsJSResponder;
    const node2 = arg1.stateNode.node;
    if (!flag) {
      flag = false;
    }
    setIsJSResponder2(node2, true, flag);
  }
}
