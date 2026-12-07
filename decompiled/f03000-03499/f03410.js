function PressableVirtualText(arg0) {
  let tmp3;
  let tmp4;
  const textProps = arg0.textProps;
  const ref = arg0.ref;
  [tmp3, tmp4] = closure_1_8(arg0.textPressabilityProps);
  const obj = {};
  const jsx = closure_1_7.jsx;
  const NativeVirtualText = closure_1_5.NativeVirtualText;
  const tmp2 = closure_1_8(arg0.textPressabilityProps);
  HermesBuiltin.arraySpread(obj, textProps);
  HermesBuiltin.arraySpread(obj, tmp4);
  obj.isHighlighted = tmp3;
  obj.isPressable = true;
  obj.ref = ref;
  return jsx(NativeVirtualText, obj);
}
