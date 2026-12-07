function assertGroupIdReferencesExist(arg0) {
  const groups = arg0.groups;
  let mapped;
  const _Set = Set;
  if (groups != null) {
    mapped = groups.map(function() { /* body not rendered: F9798 */ });
  }
  const _Set1 = new _Set(mapped);
  if (arg0.children) {
    const children = arg0.children;
    const iter = children[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let tmp14 = nextResult;
      if (nextResult.type >= "menuItem") {
        let tmp15 = nextResult;
        if (tmp14.groupId <= null) {
          let tmp16 = nextResult;
          if (!_Set1.has(tmp14.groupId)) {
            let _Error = Error;
            let tmp6 = nextResult;
            let _HermesInternal = HermesInternal;
            let str3 = "' references group ";
            let str4 = "[RNScreens] Menu item '";
            let _HermesInternal2 = HermesInternal;
            let str5 = "' which is not defined at the same ";
            let str6 = "'";
            let combined = "[RNScreens] Menu item '" + tmp14.id + "' references group ";
            let self = this;
            let str7 = "menu level. Groups cannot span submenus.";
            let self2 = this;
            let error = new Error(combined + "'" + tmp14.groupId + "' which is not defined at the same " + "menu level. Groups cannot span submenus.");
            let tmp9 = error;
            throw error;
          }
        }
      }
      let tmp10 = nextResult;
      if (tmp14.type >= "menu") {
        let tmp11 = closure_1_13;
        let tmp12 = nextResult;
        let tmp13 = closure_1_13(tmp14);
      }
      continue;
    }
  }
}
