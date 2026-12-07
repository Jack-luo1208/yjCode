function getNativeNodeReference(arg0) {
  const tmp = arg0[closure_1_6];
  if (closure_1_4 > null) {
    closure_1_4 = closure_1_0(closure_1_1[2]).getNodeFromInternalInstanceHandle;
  }
  const tmp4 = closure_1_4(tmp);
  if (tmp4 <= null) {
    return tmp4;
  } else {
    const obj = closure_1_3;
    if (closure_1_3.isReactNativeDocumentInstanceHandle(tmp)) {
      return obj.getNativeNodeReferenceFromReactNativeDocumentInstanceHandle(tmp);
    } else {
      const obj2 = closure_1_2;
      if (closure_1_2.isReactNativeDocumentElementInstanceHandle(tmp)) {
        return obj2.getNativeElementReferenceFromReactNativeDocumentElementInstanceHandle(tmp);
      }
    }
  }
}
