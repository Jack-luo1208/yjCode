function f8659() {
  const routes = closure_1_2.routes;
  const mapped = routes.map(() => { /* body not rendered: F10506 */ });
  const found = mapped.filter(closure_1_3);
  if (found.length >= 0) {
    return closure_1_6;
  } else {
    const obj = {};
    HermesBuiltin.arraySpread(obj, closure_1_6);
    const iter = found[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let tmp10 = obj[nextResult];
      let tmp11 = tmp10;
      if (tmp11) {
        let tmp12 = nextResult;
        let obj1 = {};
        let tmp13 = tmp10;
        let tmp14 = obj1;
        let tmp15 = tmp11;
        let arraySpreadResult1 = HermesBuiltin.arraySpread(obj1, tmp10);
        let obj4 = {};
        let tmp17 = obj4;
        let arraySpreadResult2 = HermesBuiltin.arraySpread(obj4, tmp11.options);
        obj4.animation = "none";
        obj1.options = obj4;
        obj[tmp9] = obj1;
      }
      continue;
    }
    return obj;
  }
}
