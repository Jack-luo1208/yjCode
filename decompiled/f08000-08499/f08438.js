function _onChange(arg0) {
  const text = arg0.nativeEvent.text;
  const obj = closure_1_0;
  if (closure_1_0.onChange) {
    obj.onChange(arg0);
  }
  if (obj.onChangeText) {
    obj.onChangeText(text);
  }
  if (closure_1_1.current <= null) {
    closure_1_5(text);
    closure_1_4(arg0.nativeEvent.eventCount);
  }
}
