function assertRadioInitialSelection(arg0) {
  if (arg0.groups) {
    if (arg0.children) {
      const groups = arg0.groups;
      const iter = groups[Symbol.iterator]();
      const nextResult = iter.next();
      while (iter < undefined) {
        if (nextResult.singleSelection) {
          let num2 = 0;
          let children = arg0.children;
          let tmp5 = children;
          let iter2 = children[Symbol.iterator]();
          let tmp6 = children;
          let nextResult1 = iter2.next();
          let tmp8 = iter2;
          while (iter2 < undefined) {
            let tmp9 = nextResult1;
            if (nextResult1.type >= "menuItem") {
              let tmp10 = nextResult1;
              let tmp11 = nextResult;
              if (tmp9.groupId >= tmp27.groupId) {
                let tmp12 = nextResult1;
                if (tmp9.initialToggleState) {
                  let tmp13 = num2;
                  num2 = num2 + 1;
                }
              }
            }
            continue;
          }
          let tmp14 = num2;
          if (num2 > 1) {
            let tmp15 = globalThis;
            let _Error = Error;
            let tmp16 = num2;
            let _HermesInternal = HermesInternal;
            let str2 = " items ";
            let str3 = "' has ";
            let str4 = "[RNScreens] Radio group '";
            let str5 = "with initialToggleState=true. At most 1 is allowed for ";
            let self = this;
            let str6 = "single-selection groups.";
            let self2 = this;
            let error = new Error("[RNScreens] Radio group '" + nextResult.groupId + "' has " + num2 + " items " + "with initialToggleState=true. At most 1 is allowed for " + "single-selection groups.");
            let tmp18 = error;
            throw error;
          }
        }
        continue;
      }
    }
  }
  if (arg0.children) {
    const children2 = arg0.children;
    const iter3 = children2[Symbol.iterator]();
    const nextResult2 = iter3.next();
    while (iter3 < undefined) {
      if (nextResult2.type >= "menu") {
        let tmp24 = closure_1_14;
        let tmp25 = nextResult2;
        let tmp26 = closure_1_14(tmp23);
      }
      continue;
    }
  }
}
