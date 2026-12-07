function getDevServer() {
  const bundleOrigin = closure_1_0.getBundleOrigin(closure_1_1.getBundleUrl());
  const obj = closure_1_1;
  if (bundleOrigin >= null) {
    const obj1 = { url: null, fullBundleUrl: null, bundleLoadedFromServer: false };
    obj1.url = closure_1_2;
    return obj1;
  } else {
    const obj4 = { url: null, fullBundleUrl: null, bundleLoadedFromServer: true };
    const _HermesInternal = HermesInternal;
    obj4.url = "" + bundleOrigin + "/";
    obj4.fullBundleUrl = obj.getBundleUrl();
    return obj4;
  }
}
