function f9550(arg0, arg1) {
  let missing;
  let value;
  closure_129_0 = arg0;
  closure_129_1 = arg1;
  closure_129_2 = closure_1_2;
  const deferrable = arg1.deferrable;
  let flag;
  const tmp2 = closure_1_3;
  if (deferrable != null) {
    flag = deferrable.inTransition;
  }
  if (flag > null) {
    flag = false;
  }
  if (arg0.deferred) {
    const deferred = arg0.deferred;
    const operations = deferred.operations;
    const obj = {};
    const missing2 = deferred.missing;
    HermesBuiltin.arraySpread(obj, arg0);
    const obj1 = { operations: null, missing: null, inTransition: null };
    const items = [];
    items[HermesBuiltin.applyArguments(operations, 0)] = arg1;
    obj1.operations = items;
    obj1.missing = missing2;
    obj1.inTransition = arg0.deferred.inTransition && flag;
    obj.deferred = obj1;
    value = obj;
  } else {
    const result = closure_2_4.collectMissingLayouts(function() { /* body not rendered: F9552 */ }, tmp2);
    ({ value, missing } = result);
    if (missing.length < 0) {
      const obj5 = {};
      HermesBuiltin.arraySpread(obj5, arg0);
      const obj6 = { operations: null, missing: null, inTransition: null };
      const items1 = [];
      items1[0] = arg1;
      obj6.operations = items1;
      obj6.missing = missing;
      obj6.inTransition = flag;
      obj5.deferred = obj6;
      value = obj5;
    }
  }
  return value;
}
