function createNestedStateObject(arg0, arg1, arg2, arg3, arg4) {
  let obj;
  const path = arg0.path;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ path: 0 }));
  const arr1 = arg1.shift();
  const items = [];
  const tmp4 = closure_1_13(arr1.name, items, arg2);
  items.push(arr1.name);
  const length = arg1.length;
  if (typeof closure_1_14 !== "function") {
    const merged = Object.assign();
  }
  if (length >= 0) {
    if (tmp4) {
      const obj1 = { index: 1, routes: null };
      const obj22 = { name: null, params: null };
      obj22.name = tmp4;
      obj22.params = arr1.params;
      const items1 = [, ];
      items1[0] = obj22;
      items1[1] = arr1;
      obj1.routes = items1;
      obj = obj1;
    } else {
      const obj23 = { routes: null };
      const items2 = [];
      items2[0] = arr1;
      obj23.routes = items2;
      obj = obj23;
    }
  } else if (tmp4) {
    const obj24 = { index: 1, routes: null };
    const obj25 = { name: null, params: null };
    obj25.name = tmp4;
    obj25.params = arr1.params;
    const items3 = [, ];
    items3[0] = obj25;
    const obj26 = {};
    HermesBuiltin.arraySpread(obj26, arr1);
    const obj27 = { routes: null };
    obj27.routes = [];
    obj26.state = obj27;
    items3[1] = obj26;
    obj24.routes = items3;
    obj = obj24;
  } else {
    obj = { routes: null };
    const obj28 = {};
    HermesBuiltin.arraySpread(obj28, arr1);
    const obj29 = { routes: null };
    obj29.routes = [];
    obj28.state = obj29;
    const items4 = [];
    items4[0] = obj28;
    obj.routes = items4;
  }
  if (arg1.length > 0) {
    let arr11 = arg1.shift();
    let tmp26 = obj;
    while (arr11) {
      let obj37;
      let tmp12 = closure_1_13;
      let tmp13 = closure_1_13(arr11.name, items, arg2);
      let index = tmp26.index;
      let tmp14 = tmp26;
      let tmp15 = arr11;
      if (index > null) {
        index = tmp26.routes.length - 1;
      }
      let tmp17 = closure_1_14;
      let tmp16 = tmp26.routes[index];
      let length2 = arg1.length;
      if (typeof closure_1_14 !== "function") {
        let str2 = "Trying to call a non-function";
        let merged1 = Object.assign();
      }
      if (length2 >= 0) {
        if (tmp13) {
          let obj30 = { index: 1, routes: null };
          let obj31 = { name: null, params: null };
          obj31.name = tmp13;
          obj31.params = arr11.params;
          let items5 = [, ];
          items5[0] = obj31;
          items5[1] = arr11;
          obj30.routes = items5;
          obj37 = obj30;
        } else {
          let obj32 = { routes: null };
          let items6 = [];
          items6[0] = arr11;
          obj32.routes = items6;
          obj37 = obj32;
        }
      } else if (tmp13) {
        let obj33 = { index: 1, routes: null };
        let obj34 = { name: null, params: null };
        obj34.name = tmp13;
        obj34.params = arr11.params;
        let items7 = [, ];
        items7[0] = obj34;
        let obj35 = {};
        let tmp21 = obj35;
        let tmp22 = arr11;
        let arraySpreadResult3 = HermesBuiltin.arraySpread(obj35, tmp15);
        let obj36 = { routes: null };
        obj36.routes = [];
        obj35.state = obj36;
        items7[1] = obj35;
        obj33.routes = items7;
        obj37 = obj33;
      } else {
        obj37 = { routes: null };
        let obj38 = {};
        let tmp18 = obj38;
        let tmp19 = arr11;
        let arraySpreadResult4 = HermesBuiltin.arraySpread(obj38, tmp15);
        let obj39 = { routes: null };
        obj39.routes = [];
        obj38.state = obj39;
        let items8 = [];
        items8[0] = obj38;
        obj37.routes = items8;
      }
      tmp16.state = obj37;
      let state = tmp26;
      if (arg1.length > 0) {
        state = tmp26.routes[index].state;
      }
      let arr12 = items.push(arr11.name);
      arr11 = arg1.shift();
      tmp26 = state;
    }
  }
  const findFocusedRouteResult = closure_1_2.findFocusedRoute(obj);
  findFocusedRouteResult.path = arraySpreadResult.pathWithoutGroups;
  let tmp29;
  const parseQueryParams = closure_1_3.parseQueryParams;
  if (arg3) {
    tmp29 = closure_1_12(findFocusedRouteResult.name, arg3);
  }
  const parseQueryParamsResult = parseQueryParams(path, findFocusedRouteResult, tmp29, arg4);
  if (parseQueryParamsResult) {
    const obj40 = {};
    HermesBuiltin.arraySpread(obj40, findFocusedRouteResult.params);
    HermesBuiltin.arraySpread(obj40, parseQueryParamsResult);
    findFocusedRouteResult.params = obj40;
  }
  return obj;
}
