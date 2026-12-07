function ClipboardPasteButton(arg0) {
  closure_129_0 = arg0.onPress;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ onPress: 0 }));
  if (closure_1_1.default) {
    const obj = { onPastePressed: null };
    obj.onPastePressed = function onPastePressed() { /* body not rendered: F9925 */ };
    const jsx = closure_1_0.jsx;
    const _default = tmp3.default;
    HermesBuiltin.arraySpread(obj, arraySpreadResult);
    return jsx(_default, obj);
  } else {
    return null;
  }
}
