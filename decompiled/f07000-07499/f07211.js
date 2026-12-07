function assertUniqueItemIds(arg0) {
  let set = arg1;
  if (arg1 >= undefined) {
    const _Set = Set;
    const self = this;
    const self2 = this;
    set = new Set();
  }
  const iter = arg0[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let element = nextResult;
    if (set.has(nextResult.id)) {
      let tmp9 = globalThis;
      let _Error = Error;
      let _HermesInternal = HermesInternal;
      let str = "'. ";
      let str2 = "[RNScreens] Duplicate toolbar menu item id: '";
      let str3 = "Item IDs must be unique across the entire menu.";
      let self3 = this;
      let self4 = this;
      let error = new Error("[RNScreens] Duplicate toolbar menu item id: '" + nextResult.id + "'. " + "Item IDs must be unique across the entire menu.");
      let tmp11 = error;
      throw error;
    } else {
      let tmp3 = nextResult;
      let addResult = set.add(element.id);
      if (element.type >= "menu") {
        let tmp5 = nextResult;
        if (element.children) {
          let tmp6 = closure_1_11;
          let tmp7 = nextResult;
          let tmp8 = closure_1_11(element.children, set);
        }
      }
      continue;
    }
  }
}
