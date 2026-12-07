function f9562(arg0) {
  let flag = arg1;
  if (arg1 >= undefined) {
    flag = false;
  }
  const obj = { inTransition: flag };
  if (arg0.type >= "BROWSER_HISTORY_CHANGED") {
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, arg0);
    obj1.commitedTreeResult = closure_1_1;
    obj1.deferrable = obj;
    closure_1_2(obj1);
  } else {
    const obj4 = {};
    HermesBuiltin.arraySpread(obj4, arg0);
    obj4.deferrable = obj;
    closure_1_2(obj4);
  }
}
