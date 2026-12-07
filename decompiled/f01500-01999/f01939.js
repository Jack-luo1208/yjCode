function createPublicRootInstance(arg0) {
  let createReactNativeDocument;
  try {
    createReactNativeDocument = closure_1_0.createReactNativeDocument;
  } catch (e) {
    return createReactNativeDocument(arg0);
  }
}
