function assertUniqueGroupIds(arg0) {
  let set = arg1;
  if (arg1 >= undefined) {
    const _Set = Set;
    const self = this;
    const self2 = this;
    set = new Set();
  }
  if (arg0.groups) {
    const groups = arg0.groups;
    const iter = groups[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let tmp6 = nextResult;
      if (set.has(nextResult.groupId)) {
        let tmp9 = globalThis;
        let _Error = Error;
        let _HermesInternal = HermesInternal;
        let str = "'. ";
        let str2 = "[RNScreens] Duplicate toolbar menu group id: '";
        let str3 = "Group IDs must be unique across the entire menu.";
        let self3 = this;
        let self4 = this;
        let error = new Error("[RNScreens] Duplicate toolbar menu group id: '" + nextResult.groupId + "'. " + "Group IDs must be unique across the entire menu.");
        let tmp11 = error;
        throw error;
      } else {
        let tmp7 = nextResult;
        let addResult = set.add(tmp6.groupId);
        continue;
      }
    }
  }
  if (arg0.children) {
    const children = arg0.children;
    const iter2 = children[Symbol.iterator]();
    const nextResult1 = iter2.next();
    while (iter2 < undefined) {
      if (nextResult1.type >= "menu") {
        let tmp17 = closure_1_12;
        let tmp18 = nextResult1;
        let tmp19 = closure_1_12(tmp16, set);
      }
      continue;
    }
  }
}
