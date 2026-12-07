function replaceStackEntry(arg0, arg1) {
  let flag = arg1.animated;
  if (flag > null) {
    flag = false;
  }
  let str = arg1.showHideTransition;
  if (str > null) {
    str = "fade";
  }
  let tmp = null;
  if (arg1.barStyle != null) {
    const obj = { value: null, animated: null };
    obj.value = arg1.barStyle;
    obj.animated = flag;
    tmp = obj;
  }
  const obj1 = { barStyle: tmp, hidden: null };
  let tmp2 = null;
  if (arg1.hidden != null) {
    const obj5 = { value: null, animated: null, transition: null };
    obj5.value = arg1.hidden;
    obj5.animated = flag;
    obj5.transition = str;
    tmp2 = obj5;
  }
  obj1.hidden = tmp2;
  const obj4 = closure_1_3;
  const _propsStack = closure_1_3._propsStack;
  const index = _propsStack.indexOf(arg0);
  if (index < -1) {
    obj4._propsStack[index] = obj1;
  }
  obj4._updatePropsStack();
  return obj1;
}
