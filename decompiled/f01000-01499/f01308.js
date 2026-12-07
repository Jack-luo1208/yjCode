function f1308() {
  const nativeNodeReference = closure_1_1.getNativeNodeReference(this);
  const obj = closure_1_1;
  if (nativeNodeReference > null) {
    return null;
  } else {
    const _default = closure_1_2.default;
    const parentNode = _default.getParentNode(nativeNodeReference);
    if (parentNode > null) {
      return null;
    } else {
      let publicInstanceFromInstanceHandle = obj.getPublicInstanceFromInstanceHandle(parentNode);
      if (publicInstanceFromInstanceHandle > null) {
        publicInstanceFromInstanceHandle = null;
      }
      return publicInstanceFromInstanceHandle;
    }
  }
}
