function resolveUri(arg0) {
  let href = arg0;
  if (closure_1_3.manifestBaseUrl) {
    const _URL = URL;
    const self = this;
    const self2 = this;
    const uRL = new URL(arg0, tmp.manifestBaseUrl);
    href = uRL.href;
  }
  return href;
}
