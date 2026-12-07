function renderProp(arg0) {
  let item;
  closure_0 = arg0;
  if (closure_3 > 1) {
    ({ item, index: closure_1 } = arg0);
    const _Array = Array;
    closure_1_7(Array.isArray(item), "Expected array of items with numColumns > 1");
    const obj1 = { style: null, children: null };
    const jsx2 = closure_1_4.jsx;
    const _default = closure_1_1.default;
    obj1.style = closure_1_5.compose(closure_1_10.row, closure_2);
    obj1.children = item.map(function() { /* body not rendered: F11103 */ });
    return jsx2(_default, obj1);
  } else {
    let jsxResult;
    if (typeof closure_4 !== "function") {
      const merged = Object.assign();
    }
    if (closure_0) {
      const obj = {};
      const jsx = closure_1_4.jsx;
      HermesBuiltin.arraySpread(obj, arg0);
      jsxResult = jsx(tmp3, obj);
    } else {
      jsxResult = null;
      if (closure_1) {
        jsxResult = tmp4(arg0);
      }
    }
    return jsxResult;
  }
}
