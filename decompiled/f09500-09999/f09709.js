function _loop() {
  let removeFileSystemExtensions;
  let result;
  let stripInvisibleSegmentsFromPath;
  const tmp = closure_1_12;
  const obj = closure_2_0;
  const str = closure_2_0.removeFileSystemExtensions(closure_2_0.removeFileSystemDots(closure_1_12.source));
  const replaced = str.replace(/^\//, "");
  let str2 = ".js";
  const obj2 = /\.[tj]sx?$/;
  if (obj2.test(replaced)) {
    str2 = "";
  }
  const combined = "" + "./" + replaced + str2;
  closure_129_0 = combined;
  const str3 = obj.removeFileSystemExtensions(obj.removeFileSystemDots(tmp.source));
  const replaced1 = str3.replace(/^\//, "");
  const shouldLinkExternallyResult = closure_2_2.shouldLinkExternally(tmp.destination);
  const destination = tmp.destination;
  if (shouldLinkExternallyResult) {
    result = destination;
  } else {
    ({ stripInvisibleSegmentsFromPath, removeFileSystemExtensions } = obj);
    const str4 = removeFileSystemExtensions(obj.removeFileSystemDots(destination));
    result = stripInvisibleSegmentsFromPath(str4.replace(/^\//, ""));
  }
  closure_129_1 = result;
  if (closure_1_3.some(function() { /* body not rendered: F10857 */ })) {
    return 0;
  } else {
    let found;
    if (!shouldLinkExternallyResult) {
      if (typeof closure_1_11 !== "function") {
        const merged = Object.assign();
      }
      if (closure_1_10 > null) {
        closure_1_10 = closure_1_7.map(() => { /* body not rendered: F10856 */ });
      }
      found = closure_1_10.find(() => { /* body not rendered: F10858 */ });
    }
    let tmp13 = result;
    if (!shouldLinkExternallyResult) {
      let nameWithoutInvisible;
      if (found != null) {
        nameWithoutInvisible = found.nameWithoutInvisible;
      }
      tmp13 = nameWithoutInvisible;
    }
    if (!shouldLinkExternallyResult) {
      let contextKey;
      if (found != null) {
        contextKey = found.contextKey;
      }
      result = contextKey;
    }
    if (result) {
      if (tmp13 < undefined) {
        closure_1_7.push(combined);
        const obj1 = { source: null, destination: null, destinationContextKey: null, permanent: null, external: null, methods: null };
        obj1.source = replaced1;
        obj1.destination = tmp13;
        obj1.destinationContextKey = result;
        const _Boolean = Boolean;
        obj1.permanent = Boolean(tmp.permanent);
        obj1.external = shouldLinkExternallyResult;
        obj1.methods = tmp.methods;
        closure_1_8[replaced1] = obj1;
      }
    }
    if (closure_1_1.preserveApiRoutes) {
      const _Error = Error;
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const error = new Error("Redirect destination \"" + tmp.destination + "\" does not exist.");
      throw error;
    } else {
      return 0;
    }
  }
}
