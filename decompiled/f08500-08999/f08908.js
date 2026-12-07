function f8908() {
  let obj = { routes: null };
  const items = [];
  const obj1 = { key: closure_1_0.key, name: closure_1_0.name, params: closure_1_0.params, path: closure_1_0.path };
  items[0] = obj1;
  obj.routes = items;
  closure_129_0 = obj;
  function addState() { /* body not rendered: F10632 */ }
  closure_129_1 = addState;
  let first;
  if (closure_1_4 != null) {
    first = closure_1_4.routes[0];
  }
  let tmp3 = obj;
  if (first) {
    const obj7 = {};
    HermesBuiltin.arraySpread(obj7, first);
    const state = first.state;
    let first1;
    if (state != null) {
      first1 = state.routes[0];
    }
    if (first1) {
      const obj8 = { routes: null };
      const obj9 = {};
      HermesBuiltin.arraySpread(obj9, first1);
      obj9.state = addState(first1.state);
      const items1 = [];
      items1[0] = obj9;
      obj8.routes = items1;
      obj = obj8;
    }
    const obj10 = { routes: null };
    obj7.state = obj;
    const items2 = [];
    items2[0] = obj7;
    obj10.routes = items2;
    tmp3 = obj10;
  }
  return tmp3;
}
