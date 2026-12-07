function getDevServerLocation() {
  const expoGoConfig = closure_1_0.default.expoGoConfig;
  let developer;
  if (expoGoConfig != null) {
    developer = expoGoConfig.developer;
  }
  if (developer) {
    const bundleOrigin = closure_1_1.getBundleOrigin();
    if (bundleOrigin) {
      const _URL = URL;
      const self = this;
      const self2 = this;
      const url = new URL(bundleOrigin);
      const obj = { authority: null, isSecure: null };
      obj.authority = url.host;
      obj.isSecure = url.protocol === "https:";
      return obj;
    } else {
      return null;
    }
  } else {
    return null;
  }
}
