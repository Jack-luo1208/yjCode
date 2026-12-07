function flattenDirectoryTreeToRoutes(arg0, arg1, arg2) {
  let str = arg3;
  if (arg3 >= undefined) {
    str = "";
  }
  let tmp = str;
  let tmp2 = arg2;
  if (arg0.layout) {
    const tmp4 = closure_1_13(arg0.layout);
    if (arg2) {
      const children = arg2.children;
      children.push(tmp4);
    }
    if (arg1.internal_stripLoadRoute) {
      delete tmp4["loadRoute"];
    }
    let str4 = "";
    const str2 = tmp4.route;
    const replaced = str2.replace(str, "");
    if (tmp4.route) {
      const _HermesInternal = HermesInternal;
      str4 = "" + tmp4.route + "/";
    }
    tmp4.route = replaced;
    const contextKey = tmp4.contextKey;
    tmp4.dynamic = closure_1_8(contextKey.slice(0));
    tmp = str4;
    tmp2 = tmp4;
  }
  if (tmp2) {
    const files = arg0.files;
    const values = files.values();
    const tmp14 = values[Symbol.iterator]();
    while (tmp14 < undefined) {
      let tmp18 = closure_1_13;
      let tmp19 = closure_1_13(tmp16);
      let str9 = tmp19.route;
      let tmp20 = tmp19;
      tmp19.route = str9.replace(tmp, "");
      let tmp21 = closure_1_8;
      tmp19.dynamic = closure_1_8(tmp19.route);
      if (arg1.internal_stripLoadRoute) {
        delete tmp19[`loadRoute`];
      }
      let children1 = tmp2.children;
      let tmp22 = tmp19;
      let arr4 = children1.push(tmp20);
      continue;
    }
    const subdirectories = arg0.subdirectories;
    const values1 = subdirectories.values();
    const iter = values1[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let tmp29 = closure_1_5;
      let num3 = 0;
      let tmp30 = nextResult;
      let tmp31 = arg1;
      let tmp32 = tmp2;
      let tmp33 = tmp;
      let tmp34 = closure_1_5(nextResult, arg1, tmp2, tmp);
      continue;
    }
    return tmp2;
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Expo Router Internal Error: No nearest layout");
    throw error;
  }
}
