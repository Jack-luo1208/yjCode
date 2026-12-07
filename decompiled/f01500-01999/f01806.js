function isLoadedFromFileSystem() {
  let tmp = this.jsbundleUrl != null;
  if (tmp) {
    const jsbundleUrl = this.jsbundleUrl;
    let startsWithResult;
    if (jsbundleUrl != null) {
      startsWithResult = jsbundleUrl.startsWith("file://");
    }
    tmp = startsWithResult;
  }
  return tmp;
}
