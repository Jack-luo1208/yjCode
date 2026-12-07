function ScrollViewMarker(arg0) {
  const scrollEdgeEffects = arg0.scrollEdgeEffects;
  let left;
  const jsx = closure_1_1.jsx;
  const _default = closure_1_0.default;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ scrollEdgeEffects: 0 }));
  if (scrollEdgeEffects != null) {
    left = scrollEdgeEffects.left;
  }
  const obj = { leftScrollEdgeEffect: left, topScrollEdgeEffect: null, rightScrollEdgeEffect: null, bottomScrollEdgeEffect: null };
  let top;
  if (scrollEdgeEffects != null) {
    top = scrollEdgeEffects.top;
  }
  obj.topScrollEdgeEffect = top;
  let right;
  if (scrollEdgeEffects != null) {
    right = scrollEdgeEffects.right;
  }
  obj.rightScrollEdgeEffect = right;
  let bottom;
  if (scrollEdgeEffects != null) {
    bottom = scrollEdgeEffects.bottom;
  }
  obj.bottomScrollEdgeEffect = bottom;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  return jsx(_default, obj);
}
