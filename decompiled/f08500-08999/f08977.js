function f8977(arg0) {
  let str;
  let tmp;
  let tmp2;
  [tmp, tmp2] = arg0;
  const items = [, ];
  items[0] = tmp;
  if (typeof tmp2 === "string") {
    str = tmp2;
  } else {
    str = "";
    if (typeof tmp2 === "object") {
      str = "";
    }
  }
  if (typeof str === "object") {
    if (str < null) {
      const obj = { initialRouteName: null, screens: null };
      obj.initialRouteName = str.initialRouteName;
      let fromEntriesResult;
      if (str.screens) {
        const _Object = Object;
        const _Object2 = Object;
        const entries = Object.entries(str.screens);
        fromEntriesResult = fromEntries(entries.map(() => { /* body not rendered: F8977 */ }));
      }
      obj.screens = fromEntriesResult;
    }
    items[1] = {};
    return items;
  }
}
