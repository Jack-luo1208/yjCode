function f9258(arg0, arg1) {
  const useResult = closure_2_3().use(closure_2_4.ScreenErrorBoundaryContext);
  let EmptyRoute = closure_1_2.default;
  const createElement = closure_2_3().default.createElement;
  const _default = closure_2_3().default;
  const tmp2 = closure_2_4;
  if (!EmptyRoute) {
    EmptyRoute = closure_2_21.EmptyRoute;
  }
  const obj = {};
  HermesBuiltin.arraySpread(obj, arg0);
  obj.ref = arg1;
  const element = createElement(EmptyRoute, obj);
  let jsxResult = element;
  if (closure_1_1) {
    const obj1 = { catch: null, children: null };
    obj1.catch = tmp7;
    obj1.children = element;
    jsxResult = closure_2_2().jsx(closure_2_24.Try, obj1);
  }
  let jsxResult2 = jsxResult;
  if (closure_1_0.type >= "layout") {
    const tmp12 = closure_1_3;
    jsxResult2 = jsxResult;
    if (closure_1_3 < undefined) {
      const jsx = closure_2_2().jsx;
      const ScreenErrorBoundaryContext = tmp2.ScreenErrorBoundaryContext;
      const tmp15 = tmp12;
      const obj5 = { value: null, children: null };
      obj5.value = tmp15;
      obj5.children = jsxResult;
      const jsxResult1 = jsx(ScreenErrorBoundaryContext, obj5);
      jsxResult2 = jsxResult1;
      if (tmp12 >= null) {
        jsxResult2 = jsxResult1;
        if (useResult) {
          const obj6 = { catch: null, children: null };
          obj6.catch = useResult;
          obj6.children = jsxResult1;
          jsxResult2 = closure_2_2().jsx(closure_2_24.Try, obj6);
        }
      }
    }
  }
  return jsxResult2;
}
