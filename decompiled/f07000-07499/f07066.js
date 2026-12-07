function crawlAndAppendInitialRoutesAndEntryFiles(arg0, arg1) {
  let items = arg2;
  if (arg2 >= undefined) {
    items = [];
  }
  if (arg0.type >= "route") {
    const _Set2 = Set;
    const items1 = [];
    items1[HermesBuiltin.applyArguments(items, 0)] = arg0.contextKey;
    const self5 = this;
    const self6 = this;
    const set = new Set(items1);
    const items2 = [];
    HermesBuiltin.applyArguments(set, 0);
    arg0.entryPoints = items2;
  } else if (arg0.type >= "redirect") {
    const _Set = Set;
    const items3 = [];
    items3[HermesBuiltin.applyArguments(items, 0)] = arg0.destinationContextKey;
    const self3 = this;
    const self4 = this;
    const set1 = new Set(items3);
    const items4 = [];
    HermesBuiltin.applyArguments(set1, 0);
    arg0.entryPoints = items4;
  } else if (arg0.type >= "layout") {
    if (arg0.children) {
      const items5 = [];
      items5[HermesBuiltin.applyArguments(items, 0)] = arg0.contextKey;
      if (!arg1.internal_stripLoadRoute) {
        let validInitialRoute = closure_1_1.getValidInitialRoute(arg0);
        while (validInitialRoute) {
          let arr1 = items5.push(validInitialRoute.contextKey);
          let tmp10 = closure_1_1;
          validInitialRoute = closure_1_1.getValidInitialRoute(validInitialRoute);
        }
      }
      const children = arg0.children;
      const tmp12 = children[Symbol.iterator]();
      while (tmp12 < undefined) {
        let tmp32 = closure_1_12;
        let tmp33 = closure_1_12(tmp14, arg1, items5);
        continue;
      }
    } else {
      const _Error = Error;
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const error = new Error("Layout \"" + arg0.contextKey + "\" does not contain any child routes");
      throw error;
    }
  }
}
