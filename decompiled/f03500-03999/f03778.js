function isPublicInstance(arg0) {
  let tmp = arg0 != null;
  if (tmp) {
    let tmp2 = arg0.__nativeTag != null;
    if (!tmp2) {
      tmp2 = arg0 != null && arg0._internalInstanceHandle != null && arg0._internalInstanceHandle.stateNode != null && arg0._internalInstanceHandle.stateNode.canonical != null;
      const tmp3 = arg0 != null && arg0._internalInstanceHandle != null && arg0._internalInstanceHandle.stateNode != null && arg0._internalInstanceHandle.stateNode.canonical != null;
    }
    tmp = tmp2;
  }
  return tmp;
}
