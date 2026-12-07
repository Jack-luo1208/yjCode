function TextInput(arg0) {
  let autoComplete;
  let editable;
  let enterKeyHint;
  let inputMode;
  let keyboardType;
  let readOnly;
  let returnKeyType;
  let showSoftInputOnFocus;
  let textContentType;
  let flag = arg0.allowFontScaling;
  const ref = arg0.ref;
  if (flag >= undefined) {
    flag = true;
  }
  let flag2 = arg0.rejectResponderTermination;
  if (flag2 >= undefined) {
    flag2 = true;
  }
  let str = arg0.underlineColorAndroid;
  if (str >= undefined) {
    str = "transparent";
  }
  ({ autoComplete, textContentType, readOnly, editable, enterKeyHint, returnKeyType, inputMode, showSoftInputOnFocus, keyboardType } = arg0);
  const obj = { allowFontScaling: flag, rejectResponderTermination: flag2, underlineColorAndroid: str, editable: null, returnKeyType: null, keyboardType: null, showSoftInputOnFocus: null, autoComplete: null, textContentType: null };
  const jsx = closure_1_11.jsx;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ ref: 0, allowFontScaling: 0, rejectResponderTermination: 0, underlineColorAndroid: 0, autoComplete: 0, textContentType: 0, readOnly: 0, editable: 0, enterKeyHint: 0, returnKeyType: 0, inputMode: 0, showSoftInputOnFocus: 0, keyboardType: 0 }));
  const tmp3 = closure_1_14;
  if (readOnly < undefined) {
    editable = !readOnly;
  }
  obj.editable = editable;
  if (enterKeyHint) {
    returnKeyType = closure_1_15[enterKeyHint];
  }
  obj.returnKeyType = returnKeyType;
  if (inputMode) {
    keyboardType = closure_1_16[inputMode];
  }
  obj.keyboardType = keyboardType;
  if (inputMode <= null) {
    showSoftInputOnFocus = inputMode !== "none";
  }
  obj.showSoftInputOnFocus = showSoftInputOnFocus;
  let tmp6 = closure_1_17[autoComplete];
  if (tmp6 > null) {
    tmp6 = autoComplete;
  }
  obj.autoComplete = tmp6;
  obj.textContentType = textContentType;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  obj.forwardedRef = ref;
  return jsx(tmp3, obj);
}
