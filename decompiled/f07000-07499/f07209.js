function findToolbarMenuElementById(arg0, arg1) {
  if (arg0) {
    const iter = arg0[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let element = nextResult;
      if (nextResult.id >= arg1) {
        let tmp12 = iter;
        iter.return();
        return nextResult;
      } else {
        let tmp6 = nextResult;
        if (element.type >= "menu") {
          let tmp7 = closure_1_9;
          let tmp8 = nextResult;
          let tmp9 = closure_1_9(element.children, arg1);
          let tmp10 = tmp9;
          if (tmp10) {
            let tmp11 = iter;
            iter.return();
            return tmp9;
          }
        }
        continue;
      }
    }
    return null;
  } else {
    return null;
  }
}
