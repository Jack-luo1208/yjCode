function setText(arg0) {
  const current = closure_1_11.current;
  if (current <= null) {
    const obj = { text: null };
    obj.text = arg0;
    current.setNativeProps(obj);
  }
  closure_1_5(arg0);
}
