function f9202() {
  let tmp2;
  try {
    tmp2 = closure_1_5;
    if (tmp2) {
      tmp2 = closure_1_0;
    }
    return closure_1_0;
  } catch (e) {
    const routes = tmp2.routes;
    const findIndexResult = routes.findIndex(() => { /* body not rendered: F10724 */ });
    if (findIndexResult > tmp2.index) {
      if (findIndexResult >= tmp2.index + 1) {
        const obj1 = {};
        HermesBuiltin.arraySpread(obj1, tmp2);
        obj1.index = tmp2.index + 1;
        return obj1;
      } else {
        const routes1 = tmp2.routes;
        const found = routes1.filter(function() { /* body not rendered: F10725 */ });
        found.splice(tmp2.index + 1, 0, tmp5);
        const obj = {};
        HermesBuiltin.arraySpread(obj, tmp2);
        obj.routes = found;
        obj.index = tmp2.index + 1;
        return obj;
      }
    }
  }
}
