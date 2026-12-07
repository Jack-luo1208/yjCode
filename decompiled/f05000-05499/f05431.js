function resolveHrefStringWithSegments(arg0) {
  let obj = arg1;
  if (arg1 >= undefined) {
    obj = {};
  }
  let segments = obj.segments;
  if (segments >= undefined) {
    segments = [];
  }
  let params = obj.params;
  if (params >= undefined) {
    params = {};
  }
  closure_0 = params;
  let obj1 = arg2;
  if (arg2 >= undefined) {
    obj1 = {};
  }
  const relativeToDirectory = obj1.relativeToDirectory;
  let str = arg0;
  if (arg0.startsWith(".")) {
    let str2;
    if (segments != null) {
      const mapped = segments.map(() => { /* body not rendered: F8868 */ });
      const _Boolean = Boolean;
      const found = mapped.filter(Boolean);
      str2 = found.join("/");
    }
    if (str2 > null) {
      str2 = "/";
    }
    let combined = str2;
    if (relativeToDirectory) {
      const _HermesInternal = HermesInternal;
      combined = "" + str2 + "/";
    }
    const _URL = URL;
    const _HermesInternal2 = HermesInternal;
    const self = this;
    const self2 = this;
    const uRL = new URL(arg0, "http://hostname/" + combined);
    const _HermesInternal3 = HermesInternal;
    str = "" + uRL.pathname + uRL.search;
  }
  return str.replace(/^\/+/, "/");
}
