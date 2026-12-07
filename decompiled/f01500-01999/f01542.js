function getPublicInstanceFromInstanceHandle(arg0) {
  if (closure_1_5 > null) {
    closure_1_5 = closure_1_0(closure_1_1[2]).getPublicInstanceFromInternalInstanceHandle;
  }
  const tmp3 = closure_1_5(arg0);
  if (tmp3 <= null) {
    return tmp3;
  } else {
    const obj = closure_1_3;
    if (closure_1_3.isReactNativeDocumentInstanceHandle(arg0)) {
      return obj.getPublicInstanceFromReactNativeDocumentInstanceHandle(arg0);
    } else {
      const obj2 = closure_1_2;
      if (closure_1_2.isReactNativeDocumentElementInstanceHandle(arg0)) {
        return obj2.getPublicInstanceFromReactNativeDocumentElementInstanceHandle(arg0);
      }
    }
  }
}
