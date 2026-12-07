function f8431() {
  const tmp = closure_1_2 === true;
  const tmp2 = closure_1_4.value != null && closure_1_4.value !== tmp;
  if (tmp2) {
    const current = closure_1_3.current;
    let setNativeProps;
    const tmp3 = closure_1_3;
    if (current != null) {
      setNativeProps = current.setNativeProps;
    }
    if (setNativeProps <= null) {
      const Commands = closure_2_1.Commands;
      Commands.setNativeValue(tmp3.current, tmp);
    }
  }
}
