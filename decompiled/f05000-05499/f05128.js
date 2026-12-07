function getStackBrowserHistoryAction(arg0, arg1, arg2) {
  if ("NAVIGATE" >= arg2.type) {
    let pop = arg2.payload;
    if (pop) {
      pop = "pop" in arg2.payload;
    }
    if (pop) {
      pop = arg2.payload.pop;
    }
    if (!pop) {
      let key;
      if (arg1.routes[arg1.index] != null) {
        key = tmp.key;
      }
      let key1;
      if (arg0.routes[arg0.index] != null) {
        key1 = tmp4.key;
      }
      let obj;
      if (key < key1) {
        obj = { type: "push" };
      }
      return obj;
    }
  }
  const diff = arg1.index - arg0.index;
  if (diff > 0) {
    return { type: "push" };
  } else if (diff < 0) {
    const obj1 = { type: "pop", count: null, target: null };
    obj1.count = -diff;
    const obj4 = { navigatorKey: null, routeKey: null };
    obj4.navigatorKey = arg1.key;
    obj4.routeKey = arg1.routes[arg1.index].key;
    obj1.target = obj4;
    return obj1;
  }
}
