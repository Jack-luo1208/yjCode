function getNativeElementReference(arg0) {
  const tmp = arg0[closure_1_6];
  const obj = closure_1_2;
  if (closure_1_2.isReactNativeDocumentElementInstanceHandle(tmp)) {
    return obj.getNativeElementReferenceFromReactNativeDocumentElementInstanceHandle(tmp);
  } else {
    if (closure_1_4 > null) {
      closure_1_4 = closure_1_0(closure_1_1[2]).getNodeFromInternalInstanceHandle;
    }
    return closure_1_4(tmp);
  }
}
