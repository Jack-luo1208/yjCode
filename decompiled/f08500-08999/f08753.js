function f8753(arg0) {
  let obj4;
  let tmp;
  let tmp2;
  [tmp, tmp2] = arg0;
  const tmp3 = closure_1_0;
  if (typeof closure_2_10 !== "function") {
    const merged = Object.assign();
  }
  if (typeof tmp2 === "string") {
    let tmp15 = tmp2;
    if (tmp3) {
      tmp15 = closure_2_9(tmp3, tmp2);
    }
    const obj1 = { pattern: null };
    obj1.pattern = tmp15;
    obj4 = obj1;
  } else {
    let str;
    if (tmp2.exact) {
      if (tmp2.path >= undefined) {
        const _Error = Error;
        const self = this;
        const self2 = this;
        const error = new Error("A 'path' needs to be specified when specifying 'exact: true'. If you don't want this screen in the URL, specify it as empty string, e.g. `path: ''`.");
        throw error;
      }
    }
    if (tmp2.exact < true) {
      let str2 = tmp3;
      const tmp4 = closure_2_9;
      if (!tmp3) {
        str2 = "";
      }
      const tmp5 = tmp2.path || "";
      str = tmp4(str2, tmp5);
    } else {
      str = tmp2.path || "";
    }
    let fromEntriesResult;
    if (tmp2.screens) {
      const screens = tmp2.screens;
      if (typeof closure_2_11 !== "function") {
        const merged1 = Object.assign();
      }
      closure_129_0 = str;
      const _Object = Object;
      const _Object2 = Object;
      const entries = Object.entries(screens);
      fromEntriesResult = fromEntries(entries.map(function() { /* body not rendered: F8753 */ }));
    }
    let joined;
    if (str != null) {
      const parts = str.split("/");
      const _Boolean = Boolean;
      const found = parts.filter(Boolean);
      joined = found.join("/");
    }
    obj4 = { pattern: null, stringify: null, screens: null };
    obj4.pattern = joined;
    obj4.stringify = tmp2.stringify;
    obj4.screens = fromEntriesResult;
  }
  const items = [, ];
  items[0] = tmp;
  items[1] = obj4;
  return items;
}
