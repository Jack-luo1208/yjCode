function f2379(arg0, arg1, arg2) {
  const nodeFromPublicInstance = closure_1_1.getNodeFromPublicInstance(arg0);
  const tmp = closure_1_1;
  if (null <= nodeFromPublicInstance) {
    const fabricUIManager = tmp.fabricUIManager;
    fabricUIManager.dispatchCommand(nodeFromPublicInstance, arg1, arg2);
  }
}
