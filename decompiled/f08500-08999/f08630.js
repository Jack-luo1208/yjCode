function f8630() {
  let obj9;
  const tmp = closure_1_0;
  const obj = closure_1_1;
  const tmp2 = closure_1_3;
  const arr = closure_1_2;
  if (closure_1_0) {
    closure_129_0 = obj;
    let validInitialRoute = closure_2_6.getValidInitialRoute(tmp);
    const items = [];
    HermesBuiltin.applyArguments(tmp.children, 0);
    let route;
    const sort = items.sort;
    const sortRoutesWithInitial = closure_2_4.sortRoutesWithInitial;
    if (validInitialRoute != null) {
      route = validInitialRoute.route;
    }
    const sorted = sort(sortRoutesWithInitial(route));
    if (!validInitialRoute) {
      validInitialRoute = sorted.find(function() { /* body not rendered: F8632 */ });
    } else {
      let hasItem = obj.has(str);
      if (!hasItem) {
        hasItem = obj.has(str.replace(/\/index$/, ""));
      }
    }
    if (validInitialRoute) {
      const str3 = closure_2_5.getContextKey(validInitialRoute.contextKey);
      const tmp12 = str3.replace(/\/index$/, "") || "/";
      let obj1 = tmp2;
      const _Object = Object;
      if (tmp2 > null) {
        obj1 = {};
      }
      let tmp14 = tmp12;
      if (keys(obj1).length) {
        const obj7 = { pathname: null, params: null };
        obj7.pathname = tmp12;
        obj7.params = tmp2;
        tmp14 = obj7;
      }
      const obj8 = { href: null, targetRouteContextKey: null };
      obj8.href = tmp14;
      obj8.targetRouteContextKey = validInitialRoute.contextKey;
      obj9 = obj8;
    }
  } else {
    obj9 = { href: "/", targetRouteContextKey: null };
  }
  closure_130_0 = tmp;
  const found = arr.filter(() => { /* body not rendered: F8631 */ });
  let tmp16 = found;
  if (obj9) {
    const items1 = [];
    items1[0] = obj9;
    HermesBuiltin.applyArguments(found, 1);
    tmp16 = items1;
  }
  const obj10 = { fallbacks: tmp16, resolvedGuards: null };
  const first = tmp16[0];
  let href;
  if (first != null) {
    href = first.href;
  }
  closure_131_0 = href;
  obj10.resolvedGuards = new Map(Array.from(obj, function() { /* body not rendered: F8633 */ }));
  const map = new Map(Array.from(obj, function() { /* body not rendered: F8633 */ }));
  return obj10;
}
