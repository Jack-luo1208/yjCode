function serializePath(arg0) {
  if (arg0.opaquePath) {
    return arg0.path[0];
  } else {
    let str = "";
    const path = arg0.path;
    const tmp2 = path[Symbol.iterator]();
    while (tmp2 < undefined) {
      let tmp7 = str;
      let _HermesInternal = HermesInternal;
      str = `${"/" + tmp5}`;
      continue;
    }
    return str;
  }
}
