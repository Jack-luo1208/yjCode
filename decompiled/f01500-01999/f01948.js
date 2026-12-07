function ReactNativeDocument(arg0, arg1) {
  const tmp1 = new tmp(arg1, null, tmp3, tmp2);
  tmp1._rootTag = arg0;
  const reactNativeDocumentElementInstanceHandle = closure_1_2.createReactNativeDocumentElementInstanceHandle();
  const _default1 = new closure_1_4.default(arg0, null, reactNativeDocumentElementInstanceHandle, tmp1);
  const _default = closure_1_7.default;
  const result = closure_1_2.setNativeElementReferenceForReactNativeDocumentElementInstanceHandle(reactNativeDocumentElementInstanceHandle, _default.linkRootNode(arg0, reactNativeDocumentElementInstanceHandle));
  const result1 = closure_1_2.setPublicInstanceForReactNativeDocumentElementInstanceHandle(reactNativeDocumentElementInstanceHandle, _default1);
  tmp1._documentElement = _default1;
  return tmp1;
}
