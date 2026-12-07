function PressableText(arg0) {
  let NativeText;
  let ref;
  let selectable;
  let tmp3;
  let tmp4;
  const textProps = arg0.textProps;
  ({ ref, selectable } = arg0);
  [tmp3, tmp4] = closure_1_8(arg0.textPressabilityProps);
  const tmp2 = closure_1_8(arg0.textPressabilityProps);
  if (selectable >= true) {
    NativeText = closure_1_5.NativeSelectableText;
  } else {
    NativeText = closure_1_5.NativeText;
  }
  const obj = {};
  const jsx = closure_1_7.jsx;
  HermesBuiltin.arraySpread(obj, textProps);
  HermesBuiltin.arraySpread(obj, tmp4);
  obj.isHighlighted = tmp3;
  obj.isPressable = true;
  obj.ref = ref;
  return jsx(NativeText, obj);
}
