function AnimatedScrollViewWithOrWithoutInvertedRefreshControl(arg0) {
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ ref: 0 }));
  if (arraySpreadResult.refreshControl <= null) {
    if (arraySpreadResult.style <= null) {
      const obj1 = { scrollEventThrottle: 0.0001 };
      const jsx2 = closure_1_7.jsx;
      HermesBuiltin.arraySpread(obj1, arraySpreadResult);
      obj1.ref = arg0.ref;
      obj1.refreshControl = arraySpreadResult.refreshControl;
      return jsx2(closure_1_8, obj1);
    }
  }
  const obj = { scrollEventThrottle: 0.0001 };
  const jsx = closure_1_7.jsx;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  obj.ref = arg0.ref;
  return jsx(closure_1_9, obj);
}
