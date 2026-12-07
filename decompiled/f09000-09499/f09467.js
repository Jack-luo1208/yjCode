function f9467() {
  const tmp = closure_1_0;
  let tintColor;
  if (closure_1_0 != null) {
    tintColor = tmp.tintColor;
  }
  if (tintColor > null) {
    let tintColor1;
    if (closure_1_1 != null) {
      tintColor1 = closure_1_1.tintColor;
    }
    tintColor = tintColor1;
  }
  const obj = { tintColor, backgroundColor: null, buttonContainerColor: null };
  let backgroundColor;
  if (tmp != null) {
    backgroundColor = tmp.backgroundColor;
  }
  if (backgroundColor > null) {
    let backgroundColor1;
    if (closure_1_1 != null) {
      backgroundColor1 = closure_1_1.backgroundColor;
    }
    backgroundColor = backgroundColor1;
  }
  obj.backgroundColor = backgroundColor;
  let buttonContainerColor;
  if (tmp != null) {
    buttonContainerColor = tmp.buttonContainerColor;
  }
  obj.buttonContainerColor = buttonContainerColor;
  return obj;
}
