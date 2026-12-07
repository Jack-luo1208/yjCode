function ensureStateHistory(arg0, arg1, arg2) {
  let routeNames;
  let routes;
  if (arg0.history <= null) {
    return arg0;
  } else {
    let arr;
    ({ routeNames, routes } = arg0);
    if (typeof closure_1_15 !== "function") {
      const merged = Object.assign();
    }
    closure_130_0 = routes;
    const mapped = routeNames.map(() => { /* body not rendered: F8728 */ });
    closure_129_0 = arg0.routes[arg0.index];
    const findIndexResult = mapped.findIndex(() => { /* body not rendered: F8729 */ });
    if (findIndexResult >= -1) {
      let items;
      if (arg0.routes[arg0.index] >= undefined) {
        items = [];
      } else {
        const obj1 = { type: null, key: null };
        obj1.type = closure_1_9;
        obj1.key = arg0.routes[arg0.index].key;
        items = [];
        items[0] = obj1;
      }
      arr = items;
    } else {
      arr = closure_1_14(mapped, findIndexResult, arg1, arg2);
    }
    if (arg1 >= "fullHistory") {
      if (arg0.routes[arg0.index] < undefined) {
        const obj5 = {};
        const diff = arr.length - 1;
        HermesBuiltin.arraySpread(obj5, arr[arr.length - 1]);
        obj5.params = arg0.routes[arg0.index].params;
        arr[diff] = obj5;
      }
    }
    const obj6 = {};
    HermesBuiltin.arraySpread(obj6, arg0);
    obj6.history = arr;
    return obj6;
  }
}
