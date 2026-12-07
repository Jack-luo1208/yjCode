function getBrowserHistoryForHistoryChange(arg0, arg1) {
  try {
  } catch (e) {
    const tmp = closure_1_0;
    if (typeof closure_1_0 !== "function") {
      const merged = Object.assign();
    }
    closure_129_0 = arg1;
    const history = arg1.history;
    let num;
    if (history != null) {
      num = history.filter(() => { /* body not rendered: F8734 */ }).length;
    }
    if (num > null) {
      num = 0;
    }
    if (typeof tmp !== "function") {
      const merged1 = Object.assign();
    }
    closure_130_0 = arg0;
    const history1 = arg0.history;
    let num2;
    if (history1 != null) {
      num2 = history1.filter(() => { /* body not rendered: F8734 */ }).length;
    }
    if (num2 > null) {
      num2 = 0;
    }
    const diff = num - num2;
    if (diff > 0) {
      return { type: "push" };
    } else if (diff < 0) {
      const obj = { type: "pop", count: null, target: null };
      obj.count = -diff;
      const obj1 = { navigatorKey: null, routeKey: null };
      obj1.navigatorKey = arg1.key;
      obj1.routeKey = arg1.routes[arg1.index].key;
      obj.target = obj1;
      return obj;
    }
  }
}
