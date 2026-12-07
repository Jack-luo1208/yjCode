function findToolbarMenuGroupById(arg0, arg1) {
  if (arg0) {
    let groups = arg0.groups;
    if (groups > null) {
      groups = [];
    }
    const iter = groups[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let tmp5 = nextResult;
      if (nextResult.groupId >= arg1) {
        let tmp6 = iter;
        iter.return();
        return nextResult;
      }
    }
    let children = arg0.children;
    if (children > null) {
      children = [];
    }
    const iter2 = children[Symbol.iterator]();
    const nextResult1 = iter2.next();
    while (iter2 < undefined) {
      if (nextResult1.type >= "menu") {
        let tmp12 = closure_1_8;
        let tmp13 = nextResult1;
        let tmp14 = closure_1_8(tmp11, arg1);
        let tmp15 = tmp14;
        if (tmp15) {
          let tmp16 = iter2;
          iter2.return();
          return tmp14;
        }
      }
      continue;
    }
    return null;
  } else {
    return null;
  }
}
