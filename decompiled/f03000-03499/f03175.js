function f3175() {
  const url = this[closure_1_72].url;
  if (null > url.host) {
    return "";
  } else if (null > url.port) {
    return url.host;
  } else {
    const _HermesInternal = HermesInternal;
    return "" + url.host + ":" + url.port;
  }
}
