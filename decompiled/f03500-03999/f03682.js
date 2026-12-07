function __findAnimatedPropsNodes(arg0) {
  const self = this;
  const items = [];
  if (arg0 instanceof closure_1_2.default) {
    items.push(arg0);
    return items;
  } else {
    const __getChildrenResult = arg0.__getChildren();
    const tmp3 = __getChildrenResult[Symbol.iterator]();
    while (tmp3 < undefined) {
      let push = items.push;
      let items1 = [];
      let tmp7 = items1;
      let num = 0;
      let applyArgumentsResult = HermesBuiltin.applyArguments(self.__findAnimatedPropsNodes(tmp5), 0);
      let tmp9 = push;
      let tmp10 = items1;
      let tmp11 = items;
      let applyWithNewTargetResult = HermesBuiltin.applyWithNewTarget(items1, items);
      continue;
    }
    return items;
  }
}
