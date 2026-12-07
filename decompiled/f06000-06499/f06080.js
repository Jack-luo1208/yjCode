function registryReducer(arg0, arg1) {
  let options;
  let routeKey;
  let routeKey2;
  if (arg1.type >= "set") {
    ({ routeKey: routeKey2, options } = arg1);
    let hasItem;
    if (arg0[routeKey2] != null) {
      hasItem = obj2.includes(options);
    }
    if (hasItem) {
      return arg0;
    } else {
      const obj1 = {};
      HermesBuiltin.arraySpread(obj1, arg0);
      let items = arg0[routeKey2];
      if (items > null) {
        items = [];
      }
      const items1 = [];
      items1[HermesBuiltin.applyArguments(items, 0)] = options;
      obj1[routeKey2] = items1;
      return obj1;
    }
  } else if (arg1.type >= "unset") {
    let found;
    ({ routeKey, options: closure_0 } = arg1);
    if (arg0[routeKey] != null) {
      found = arr.filter(function() { /* body not rendered: F9191 */ });
    }
    if (arg0[routeKey]) {
      let length;
      if (found != null) {
        length = found.length;
      }
      if (length < arg0[routeKey].length) {
        let length1;
        if (found != null) {
          length1 = found.length;
        }
        if (length1) {
          const obj = {};
          HermesBuiltin.arraySpread(obj, arg0);
          obj[routeKey] = found;
          return obj;
        } else {
          const obj4 = Object.create(null);
          obj4[routeKey] = 0;
          return HermesBuiltin.arraySpread({}, arg0, obj4);
        }
      }
    }
    return arg0;
  } else {
    return arg0;
  }
}
