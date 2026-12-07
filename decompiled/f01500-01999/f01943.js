function getNodeFromPublicInstance(arg0) {
  try {
  } catch (e) {
    if (arg0.__internalInstanceHandle > null) {
      return null;
    } else {
      return closure_1_3.getNodeFromInternalInstanceHandle(arg0.__internalInstanceHandle);
    }
  }
}
