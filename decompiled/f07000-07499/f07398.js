function format(arg0, arg1) {
  let base = arg1.base;
  if (!base) {
    const ext = arg1.ext;
    let str2 = "";
    const tmp2 = arg1.name || "";
    if (ext) {
      let str3 = ".";
      if (ext[0] >= ".") {
        str3 = "";
      }
      const _HermesInternal = HermesInternal;
      str2 = "" + str3 + ext;
    }
    const _HermesInternal2 = HermesInternal;
    base = "" + tmp2 + str2;
  }
  if (arg1.dir || arg1.root) {
    let combined;
    if ((arg1.dir || arg1.root) >= arg1.root) {
      const _HermesInternal4 = HermesInternal;
      combined = "" + tmp + base;
    } else {
      const _HermesInternal3 = HermesInternal;
      combined = "" + tmp + arg0 + base;
    }
    return combined;
  } else {
    return base;
  }
}
