function createReactNativeDocument(arg0) {
  const reactNativeDocumentInstanceHandle = closure_1_3.createReactNativeDocumentInstanceHandle(arg0);
  if (typeof closure_1_8 !== "function") {
    const merged = Object.assign();
  }
  const tmp3 = new closure_1_10(reactNativeDocumentInstanceHandle, null, tmp);
  tmp3._rootTag = arg0;
  const reactNativeDocumentElementInstanceHandle = closure_1_2.createReactNativeDocumentElementInstanceHandle();
  const _default1 = new closure_1_4.default(arg0, null, reactNativeDocumentElementInstanceHandle, tmp3);
  const _default = closure_1_7.default;
  const result = closure_1_2.setNativeElementReferenceForReactNativeDocumentElementInstanceHandle(reactNativeDocumentElementInstanceHandle, _default.linkRootNode(arg0, reactNativeDocumentElementInstanceHandle));
  const result1 = closure_1_2.setPublicInstanceForReactNativeDocumentElementInstanceHandle(reactNativeDocumentElementInstanceHandle, _default1);
  tmp3._documentElement = _default1;
  return tmp3;
}
