function unstable_createAnimatedComponentWithAllowlist(arg0, arg1) {
  closure_0 = arg0;
  closure_1 = closure_0.default(arg1);
  const tmp = arg0.displayName || "Anonymous";
  class AnimatedComponent {
    constructor(arg0) {
      ref = arg0.ref;
      closure_129_0 = undefined;
      closure_129_1 = undefined;
      tmp2 = closure_1_1(HermesBuiltin.arraySpread({}, arg0, Object.assign({ ref: 0 })));
      [tmp3, tmp4] = tmp2;
      ({ passthroughAnimatedPropExplicitValues, style } = tmp3);
      closure_129_0 = style;
      style1 = undefined;
      defaultResult = closure_2_2.default(tmp4, ref);
      if (passthroughAnimatedPropExplicitValues != null) {
        style1 = passthroughAnimatedPropExplicitValues.style;
      }
      closure_129_1 = style1;
      items = [, ];
      items[0] = style1;
      items[1] = style;
      obj = {};
      memo = closure_2_3.useMemo(function() { /* body not rendered: F10341 */ }, items);
      jsx = closure_2_4.jsx;
      arraySpreadResult = HermesBuiltin.arraySpread(obj, tmp3);
      arraySpreadResult1 = HermesBuiltin.arraySpread(obj, passthroughAnimatedPropExplicitValues);
      obj.style = memo;
      obj.ref = defaultResult;
      return jsx(closure_1_0, obj);
    }
  }
  AnimatedComponent.displayName = "Animated(" + tmp + ")";
  return AnimatedComponent;
}
