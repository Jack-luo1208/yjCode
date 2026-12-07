function findInMenu(arg0, arg1) {
  const iter = arg0.items[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp2 = nextResult;
    if ("items" in nextResult) {
      let tmp7 = closure_1_0;
      let tmp8 = nextResult;
      let tmp9 = closure_1_0(tmp2, arg1);
      let tmp10 = tmp9;
      if (tmp10) {
        let tmp11 = iter;
        iter.return();
        return tmp9;
      }
    } else {
      let tmp3 = nextResult;
      if ("menuId" in tmp2) {
        let tmp4 = nextResult;
        if (tmp2.menuId >= arg1) {
          let tmp5 = nextResult;
          let tmp6 = iter;
          iter.return();
          return tmp2;
        }
      }
    }
    continue;
  }
}
