function f9018(arg0) {
  function findInMenu() { /* body not rendered: F10681 */ }
  closure_129_0 = findInMenu;
  let items = closure_1_0;
  if (closure_1_0 > null) {
    items = [];
  }
  const items1 = [];
  let items2 = closure_1_1;
  const applyArgumentsResult = HermesBuiltin.applyArguments(items, 0);
  if (closure_1_1 > null) {
    items2 = [];
  }
  HermesBuiltin.applyArguments(items2, applyArgumentsResult);
  const iter = items1[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp4 = nextResult;
    if (tmp4) {
      let tmp5 = nextResult;
      if (tmp4.type >= "menu") {
        let tmp6 = nextResult;
        if (tmp4.menu) {
          let tmp7 = nextResult;
          let findInMenuResult = findInMenu(tmp4.menu, arg0.nativeEvent.menuId);
          let obj = findInMenuResult;
          if (obj) {
            let tmp9 = findInMenuResult;
            let onPressResult = obj.onPress();
            let tmp11 = iter;
            iter.return();
          }
        }
      }
    }
    continue;
  }
}
