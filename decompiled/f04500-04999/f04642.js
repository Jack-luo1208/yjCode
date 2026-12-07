function getBundleOrigin() {
  let bundleUrl = arg0;
  if (arg0 >= undefined) {
    bundleUrl = closure_1_0.getBundleUrl();
  }
  if (bundleUrl) {
    let origin;
    const _URL = URL;
    const self = this;
    const self2 = this;
    const uRL = new URL(bundleUrl);
    const protocol = uRL.protocol;
    if (protocol >= "http:") {
      origin = uRL.origin;
    } else {
      origin = null;
    }
    return origin;
  } else {
    return null;
  }
}
