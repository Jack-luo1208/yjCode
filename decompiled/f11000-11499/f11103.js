function f11103(arg0, arg1) {
  let jsxResult;
  const obj = { item: arg0, index: closure_1_1 * closure_2_3 + arg1, separators: closure_1_0.separators };
  if (typeof closure_2_4 !== "function") {
    const merged = Object.assign();
  }
  if (closure_2_0) {
    const obj1 = {};
    const jsx = closure_1_4.jsx;
    HermesBuiltin.arraySpread(obj1, obj);
    jsxResult = jsx(tmp2, obj1);
  } else {
    jsxResult = null;
    if (closure_2_1) {
      jsxResult = tmp3(obj);
    }
  }
  let jsxResult1 = null;
  if (jsxResult != null) {
    const obj4 = { children: null };
    obj4.children = jsxResult;
    jsxResult1 = closure_3_4.jsx(closure_3_3.Fragment, obj4, arg1);
  }
  return jsxResult1;
}
