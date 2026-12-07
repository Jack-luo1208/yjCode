function getHostUri() {
  let tmp = arg0;
  if (arg0 >= undefined) {
    const expoGoConfig = closure_1_0.default.expoGoConfig;
    let developer;
    if (expoGoConfig != null) {
      developer = expoGoConfig.developer;
    }
    let tmp3 = null;
    if (developer) {
      const bundleOrigin = closure_1_1.getBundleOrigin();
      tmp3 = null;
      if (bundleOrigin) {
        const _URL = URL;
        const self = this;
        const self2 = this;
        const url = new URL(bundleOrigin);
        const obj = { authority: null, isSecure: null };
        obj.authority = url.host;
        obj.isSecure = url.protocol === "https:";
        tmp3 = obj;
      }
    }
    tmp = tmp3;
  }
  if (tmp) {
    return tmp.authority;
  } else {
    const tmp9 = closure_1_0;
    const expoConfig = closure_1_0.default.expoConfig;
    let hostUri;
    if (expoConfig != null) {
      hostUri = expoConfig.hostUri;
    }
    if (hostUri) {
      return tmp9.default.expoConfig.hostUri;
    } else if (closure_1_2.hasCustomScheme()) {
      return null;
    } else {
      const str2 = tmp9.default.linkingUri;
      const str4 = str2.replace(/^[a-zA-Z0-9+.-]+:\/\//, "");
      return str4.replace(/\/--($|\/.*$)/, "");
    }
  }
}
