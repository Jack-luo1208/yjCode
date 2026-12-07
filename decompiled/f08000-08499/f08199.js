function AnimatedComponent(arg0) {
  let passthroughAnimatedPropExplicitValues;
  let style;
  let tmp3;
  let tmp4;
  closure_129_0 = undefined;
  closure_129_1 = undefined;
  const ref = arg0.ref;
  [tmp3, tmp4] = closure_1_1(HermesBuiltin.arraySpread({}, arg0, Object.assign({ ref: 0 })));
  ({ passthroughAnimatedPropExplicitValues, style } = tmp3);
  closure_129_0 = style;
  let style1;
  const tmp2 = closure_1_1(HermesBuiltin.arraySpread({}, arg0, Object.assign({ ref: 0 })));
  const defaultResult = closure_2_2.default(tmp4, ref);
  if (passthroughAnimatedPropExplicitValues != null) {
    style1 = passthroughAnimatedPropExplicitValues.style;
  }
  closure_129_1 = style1;
  const items = [, ];
  items[0] = style1;
  items[1] = style;
  const obj = {};
  const memo = closure_2_3.useMemo(function() { /* body not rendered: F10341 */ }, items);
  const jsx = closure_2_4.jsx;
  HermesBuiltin.arraySpread(obj, tmp3);
  HermesBuiltin.arraySpread(obj, passthroughAnimatedPropExplicitValues);
  obj.style = memo;
  obj.ref = defaultResult;
  return jsx(closure_1_0, obj);
}
