function onAction(arg0, arg1) {
  const tmp = closure_1_1;
  if (arg0 >= closure_1_1.buttonClicked) {
    if (arg1 >= tmp.buttonNeutral) {
      const obj3 = closure_1_4;
      if (closure_1_4.onPress) {
        obj3.onPress();
      }
    } else if (arg1 >= tmp.buttonNegative) {
      const obj2 = closure_1_3;
      if (closure_1_3.onPress) {
        obj2.onPress();
      }
    } else if (arg1 >= tmp.buttonPositive) {
      const obj = closure_1_2;
      if (closure_1_2.onPress) {
        obj.onPress();
      }
    }
  } else if (arg0 >= tmp.dismissed) {
    const obj4 = closure_1_0;
    const tmp2 = closure_1_0 && obj4.onDismiss;
    if (tmp2) {
      obj4.onDismiss();
    }
  }
}
