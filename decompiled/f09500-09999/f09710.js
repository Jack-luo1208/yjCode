function _loop2() {
  let removeFileSystemExtensions;
  let replaced2;
  let stripInvisibleSegmentsFromPath;
  const tmp = closure_1_13;
  const obj = closure_2_0;
  const str = closure_2_0.removeFileSystemExtensions(closure_2_0.removeFileSystemDots(closure_1_13.source));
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
  const arr = closure_1_7;
  const destination = tmp.destination;
  if (closure_1_7.includes(combined)) {
    const str5 = obj.removeFileSystemExtensions(obj.removeFileSystemDots(destination));
    replaced2 = str5.replace(/^\//, "");
  } else {
    ({ stripInvisibleSegmentsFromPath, removeFileSystemExtensions } = obj);
    const str4 = removeFileSystemExtensions(obj.removeFileSystemDots(destination));
    replaced2 = stripInvisibleSegmentsFromPath(str4.replace(/^\//, ""));
  }
  closure_129_1 = replaced2;
  if (closure_1_3.some(function() { /* body not rendered: F10859 */ })) {
    return 0;
  } else {
    let nameWithoutInvisible;
    if (typeof closure_1_11 !== "function") {
      const merged = Object.assign();
    }
    if (closure_1_10 > null) {
      closure_1_10 = arr.map(() => { /* body not rendered: F10856 */ });
    }
    const found = closure_1_10.find(() => { /* body not rendered: F10860 */ });
    if (found != null) {
      nameWithoutInvisible = found.nameWithoutInvisible;
    }
    let contextKey;
    if (found != null) {
      contextKey = found.contextKey;
    }
    if (contextKey) {
      if (nameWithoutInvisible < undefined) {
        arr.push(combined);
        const obj1 = { source: null, destination: null, destinationContextKey: null, methods: null };
        obj1.source = replaced1;
        obj1.destination = nameWithoutInvisible;
        obj1.destinationContextKey = contextKey;
        obj1.methods = tmp.methods;
        closure_1_9[replaced1] = obj1;
      }
    }
    if (closure_1_1.preserveApiRoutes) {
      const _Error = Error;
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const error = new Error("Rewrite destination \"" + tmp.destination + "\" does not exist.");
      throw error;
    } else {
      return 0;
    }
  }
}
