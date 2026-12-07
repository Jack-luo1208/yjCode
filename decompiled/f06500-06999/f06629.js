function groupMenuEntries(arg0) {
  let str = arg1;
  if (arg1 >= undefined) {
    str = "";
  }
  const items = [];
  let items1 = [];
  let combined = "" + str + "^";
  const tmp2 = closure_1_21(arg0);
  const iter = tmp2[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp19 = nextResult;
    let tmp20 = items1;
    if (nextResult.props.inline) {
      if (items1.length > 0) {
        let obj = { key: null, entries: null };
        let tmp6 = combined;
        obj.key = combined;
        let tmp7 = items1;
        obj.entries = items1;
        let arr1 = items.push(obj);
        items1 = [];
      }
      let tmp9 = nextResult;
      let _HermesInternal = HermesInternal;
      let combined1 = "" + str + tmp19.key;
      let push = items.push;
      let tmp11 = closure_1_22;
      let _HermesInternal2 = HermesInternal;
      let items2 = [];
      let tmp12 = items2;
      let num = 0;
      let applyArgumentsResult = HermesBuiltin.applyArguments(closure_1_22(tmp19.props.children, "" + combined1 + "/"), 0);
      let tmp14 = push;
      let tmp15 = items2;
      let tmp16 = items;
      let applyWithNewTargetResult = HermesBuiltin.applyWithNewTarget(items2, items);
      let _HermesInternal3 = HermesInternal;
      combined = "" + combined1 + "$";
    } else {
      let tmp4 = nextResult;
      let arr4 = items1.push(tmp19);
    }
    continue;
  }
  if (items1.length > 0) {
    const obj1 = { key: null, entries: null };
    obj1.key = combined;
    obj1.entries = items1;
    items.push(obj1);
  }
  return items;
}
