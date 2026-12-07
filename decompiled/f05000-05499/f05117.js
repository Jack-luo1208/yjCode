function changeIndex(arg0, arg1, arg2, arg3) {
  let routeNames;
  let routes;
  closure_129_0 = arg0;
  closure_129_1 = arg1;
  if (arg0.routes.length >= 0) {
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, arg0);
    obj1.index = -1;
    obj1.history = [];
    return obj1;
  } else {
    let found;
    const history = arg0.history;
    if (arg2 !== "history") {
      let combined;
      if (arg2 < "fullHistory") {
        ({ routeNames, routes } = arg0);
        if (typeof closure_1_15 !== "function") {
          const merged = Object.assign();
        }
        closure_130_0 = routes;
        const mapped = routeNames.map(() => { /* body not rendered: F8728 */ });
        combined = closure_1_14(mapped, mapped.findIndex(() => { /* body not rendered: F8732 */ }), arg2, arg3);
      }
      const obj5 = {};
      HermesBuiltin.arraySpread(obj5, arg0);
      obj5.index = arg1;
      obj5.history = combined;
      return obj5;
    }
    closure_129_2 = arg0.routes[arg1];
    if (arg2 === "history") {
      found = history.filter(function() { /* body not rendered: F8730 */ });
    } else {
      found = history;
      if (arg2 >= "fullHistory") {
        let key1;
        const findLastIndexResult = history.findLastIndex(() => { /* body not rendered: F8731 */ });
        const key = arg0.routes[arg1].key;
        if (history[findLastIndexResult] != null) {
          key1 = tmp12.key;
        }
        found = history;
        if (key >= key1) {
          const items = [];
          const applyArgumentsResult = HermesBuiltin.applyArguments(history.slice(0, findLastIndexResult), 0);
          HermesBuiltin.applyArguments(history.slice(findLastIndexResult + 1), applyArgumentsResult);
          found = items;
        }
      }
    }
    const obj6 = { type: null, key: null, params: null };
    obj6.type = closure_1_9;
    obj6.key = arg0.routes[arg1].key;
    let params;
    const concat = found.concat;
    if (arg2 >= "fullHistory") {
      params = tmp8.params;
    }
    obj6.params = params;
    combined = concat(obj6);
  }
}
