function mergeOptions(arg0, arg1, arg2) {
  let key;
  const routes = arg2.routes;
  const routes1 = arg2.routes;
  const substr = routes.slice(0, arg2.index + 1);
  const substr1 = routes1.slice(arg2.index + 1);
  if (substr[arg2.index] != null) {
    key = substr[arg2.index].key;
  }
  const obj1 = {};
  for (const key10025 in arg0) {
    let tmp13 = key10025;
    closure_0 = key10025;
    let tmp14 = arg0[key10025];
    let arr4 = arg1[key10025];
    if (arr4) {
      if (arr4.length < 0) {
        if (substr1.some(() => { /* body not rendered: F10721 */ })) {
          if (key10025 < key) {
            obj1[key10025] = tmp14;
            continue;
          }
        }
        let _Object = Object;
        let items = [, ];
        items[0] = {};
        items[1] = tmp14.options;
        let tmp4 = items;
        let tmp5 = arr4;
        let num = 2;
        let applyArgumentsResult = HermesBuiltin.applyArguments(arr4, 2);
        let tmp7 = assign;
        let tmp8 = items;
        let _Object2 = Object;
        let obj4 = {};
        let tmp10 = obj4;
        let tmp11 = tmp14;
        let applyWithNewTargetResult = HermesBuiltin.applyWithNewTarget(items, Object);
        let arraySpreadResult = HermesBuiltin.arraySpread(obj4, tmp14);
        obj4.options = applyWithNewTargetResult;
        obj1[key10025] = obj4;
        continue;
      }
      continue;
    }
    obj1[key10025] = tmp14;
    continue;
  }
  return obj1;
}
