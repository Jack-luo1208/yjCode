function closeDrawer(arg0) {
  let str = "open";
  const tmp2 = closure_1_1 === "open";
  const _Boolean = Boolean;
  const history = arg0.history;
  if (tmp2) {
    let someResult;
    if (history != null) {
      someResult = history.some(() => { /* body not rendered: F10538 */ });
    }
    let tmp10 = arg0;
    if (!_Boolean(someResult)) {
      const obj1 = {};
      HermesBuiltin.arraySpread(obj1, arg0);
      let history1 = arg0.history;
      if (history1 > null) {
        history1 = [];
      }
      const items = [];
      const applyArgumentsResult = HermesBuiltin.applyArguments(history1, 0);
      if (tmp2) {
        str = "closed";
      }
      const obj4 = { type: "drawer", status: null };
      obj4.status = str;
      items[applyArgumentsResult] = obj4;
      obj1.history = items;
      tmp10 = obj1;
    }
    return tmp10;
  } else {
    let someResult1;
    if (history != null) {
      someResult1 = history.some(() => { /* body not rendered: F10538 */ });
    }
    let tmp5 = arg0;
    if (_Boolean(someResult1)) {
      const obj = {};
      HermesBuiltin.arraySpread(obj, arg0);
      let history2 = arg0.history;
      if (history2 > null) {
        history2 = [];
      }
      obj.history = history2.filter(function() { /* body not rendered: F10539 */ });
      tmp5 = obj;
    }
    return tmp5;
  }
}
