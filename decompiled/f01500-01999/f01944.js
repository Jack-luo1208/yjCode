function getInternalInstanceHandleFromPublicInstance(arg0) {
  let __internalInstanceHandle;
  try {
    __internalInstanceHandle = arg0._internalInstanceHandle;
    if (__internalInstanceHandle <= null) {
      return arg0._internalInstanceHandle;
    } else {
      __internalInstanceHandle = arg0.__internalInstanceHandle;
    }
  } catch (e) {
    return __internalInstanceHandle;
  }
}
