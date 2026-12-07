function f8815(arg0) {
  let flag;
  let tmp3;
  closure_0 = arg0;
  const items = [];
  const routes = closure_16.routes;
  if (arg0.target) {
    const found = routes.find(function() { /* body not rendered: F10602 */ });
    closure_1 = found;
    let flag2 = false;
    let tmp15 = found;
    if (!tmp15) {
      flag2 = false;
      tmp15 = found;
      if (tmp14) {
        const obj = { key: null, name: null };
        ({ target: obj.key, target: obj.name } = arg0);
        closure_1 = obj;
        flag2 = true;
        tmp15 = obj;
      }
    }
    let name;
    if (tmp15 != null) {
      name = tmp15.name;
    }
    flag = flag2;
    tmp3 = tmp15;
    if (name) {
      items.push(tmp15.name);
      flag = flag2;
      tmp3 = tmp15;
    }
  } else {
    closure_1 = routes[tmp2.index];
    const push = items.push;
    const _Object = Object;
    const keys = Object.keys(closure_9);
    const items1 = [];
    HermesBuiltin.applyArguments(keys.filter(function() { /* body not rendered: F10603 */ }), 0);
    HermesBuiltin.applyWithNewTarget(items1, items);
    flag = false;
  }
  if (tmp3 <= null) {
    let tmp20;
    if (flag) {
      const obj1 = {};
      HermesBuiltin.arraySpread(obj1, tmp3);
      obj1.key = undefined;
      tmp20 = closure_21(obj1);
    } else {
      tmp20 = closure_22[tmp3.key];
    }
    closure_2 = tmp20.navigation;
    const items2 = [];
    const concat = items2.concat;
    const items3 = [];
    items3[0] = closure_4;
    HermesBuiltin.applyArguments(items.map(function() { /* body not rendered: F10604 */ }), 1);
    const items4 = [];
    HermesBuiltin.applyArguments(items3.map(() => { /* body not rendered: F10605 */ }), 0);
    const applyWithNewTargetResult1 = HermesBuiltin.applyWithNewTarget(items4, items2);
    const found1 = applyWithNewTargetResult1.filter(() => { /* body not rendered: F10606 */ });
    const item = found1.forEach(() => { /* body not rendered: F10607 */ });
  }
}
