function pushStackEntry(arg0) {
  let flag = arg0.animated;
  if (flag > null) {
    flag = false;
  }
  let str = arg0.showHideTransition;
  if (str > null) {
    str = "fade";
  }
  let tmp = null;
  if (arg0.barStyle != null) {
    const obj = { value: null, animated: null };
    obj.value = arg0.barStyle;
    obj.animated = flag;
    tmp = obj;
  }
  const obj1 = { barStyle: tmp, hidden: null };
  let tmp2 = null;
  if (arg0.hidden != null) {
    const obj4 = { value: null, animated: null, transition: null };
    obj4.value = arg0.hidden;
    obj4.animated = flag;
    obj4.transition = str;
    tmp2 = obj4;
  }
  obj1.hidden = tmp2;
  const _propsStack = closure_1_3._propsStack;
  _propsStack.push(obj1);
  closure_1_3._updatePropsStack();
  return obj1;
}
